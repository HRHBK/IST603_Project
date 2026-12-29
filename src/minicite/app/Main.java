package minicite.app;

import java.util.Scanner;

import minicite.exception.RoomNotFoundException;
import minicite.model.Bill;
import minicite.model.Caretaker;
import minicite.model.Landlord;
import minicite.model.LightBill;
import minicite.model.PaymentMethod;
import minicite.model.Person;
import minicite.model.Tenant;
import minicite.model.WaterBill;
import minicite.service.BillService;
import minicite.service.ReportService;
import minicite.util.CurrencyFormatter;
import minicite.util.Rates;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static BillService service = new BillService();
    private static ReportService reports = new ReportService(service);
    private static Landlord landlord = new Landlord("Mr. Tabe", "670000001", "Tabe Residence");

    public static void main(String[] args) {
        loadSampleData();

        boolean running = true;
        while (running) {
            showLoginMenu();
            int choice = readInt("Choose an option: ");

            if (choice == 1) {
                staffMenu(landlord);
            } else if (choice == 2) {
                int room = readInt("Your room number: ");
                try {
                    Tenant tenant = service.findTenant(room);
                    if (tenant instanceof Caretaker) {
                        staffMenu(tenant);
                    } else {
                        tenantMenu(tenant);
                    }
                } catch (RoomNotFoundException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else if (choice == 0) {
                running = false;
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    // ---------- sample data so that the program can be tested at once ----------

    private static void loadSampleData() {
        Caretaker grace = new Caretaker("Mama Grace", "670000002", 1, 0, 25000);
        service.changeCaretaker(landlord, grace);
        service.addTenant(new Tenant("Ngwa Brian", "670000003", 2, 15000));
        service.addTenant(new Tenant("Mbah Clara", "670000004", 3, 12000));

        service.addBill(1, new LightBill("November", 30, Rates.LIGHT_RATE_PER_UNIT));
        service.addBill(2, new LightBill("November", 40, Rates.LIGHT_RATE_PER_UNIT));
        service.addBill(2, new WaterBill("November", 12, Rates.WATER_RATE_PER_UNIT));
        service.addBill(3, new LightBill("November", 55, Rates.LIGHT_RATE_PER_UNIT));
        service.createRentBills("November");

        service.payAllBills(2, PaymentMethod.MTN_MOMO);

        System.out.println("Sample data loaded: landlord Mr. Tabe, caretaker Mama Grace (room 1),");
        System.out.println("tenants Ngwa Brian (room 2) and Mbah Clara (room 3).");
    }

    // ---------- menus ----------

    private static void showLoginMenu() {
        System.out.println();
        System.out.println("===== Minicite Bill Manager =====");
        System.out.println("1. Log in as landlord");
        System.out.println("2. Log in with my room number (tenant or caretaker)");
        System.out.println("0. Exit");
    }

    // the landlord and the caretaker both use this menu
    private static void staffMenu(Person user) {
        System.out.println("Welcome, " + user.getName() + " (" + user.getRole() + ")");
        boolean loggedIn = true;

        while (loggedIn) {
            showStaffMenu(user);
            int choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1:
                        addTenant();
                        break;
                    case 2:
                        removeTenant();
                        break;
                    case 3:
                        addLightBill();
                        break;
                    case 4:
                        addWaterBill();
                        break;
                    case 5:
                        createRentBills();
                        break;
                    case 6:
                        payOneBill();
                        break;
                    case 7:
                        payAllBills();
                        break;
                    case 8:
                        reports.showBills(readInt("Room number: "));
                        break;
                    case 9:
                        reports.showSearchResults(readString("Name to search for: "));
                        break;
                    case 10:
                        reports.showAllTenants();
                        break;
                    case 11:
                        reports.showPaidTenants();
                        break;
                    case 12:
                        reports.showUnpaidTenants();
                        break;
                    case 13:
                        reports.showTotals();
                        break;
                    case 14:
                        reports.showMonthlySummary(readString("Month: "));
                        break;
                    case 15:
                        changeCaretaker(user);
                        break;
                    case 0:
                        loggedIn = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (RoomNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void showStaffMenu(Person user) {
        System.out.println();
        System.out.println("--- Staff menu ---");
        System.out.println("1. Add tenant");
        System.out.println("2. Remove tenant");
        System.out.println("3. Add light bill");
        System.out.println("4. Add water bill");
        System.out.println("5. Create rent bills for a month");
        System.out.println("6. Record payment for ONE bill");
        System.out.println("7. Record payment for ALL bills of a room");
        System.out.println("8. View one tenant's bills");
        System.out.println("9. Search tenant by name");
        System.out.println("10. View all tenants");
        System.out.println("11. View tenants who have paid");
        System.out.println("12. View tenants with unpaid bills");
        System.out.println("13. View bill totals");
        System.out.println("14. View summary of a month");
        if (user instanceof Landlord) {
            System.out.println("15. Change caretaker");
        }
        System.out.println("0. Log out");
    }

    private static void tenantMenu(Tenant tenant) {
        System.out.println("Welcome, " + tenant.getName() + " (" + tenant.getRole() + ")");
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println();
            System.out.println("--- Tenant menu ---");
            System.out.println("1. View my bills");
            System.out.println("2. View my total unpaid");
            System.out.println("3. View my payment history");
            System.out.println("0. Log out");
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    reports.showBills(tenant.getRoomNumber());
                    break;
                case 2:
                    System.out.println("Total unpaid: "
                            + CurrencyFormatter.format(tenant.getTotalUnpaid()));
                    break;
                case 3:
                    reports.showPaymentHistory(tenant.getRoomNumber());
                    break;
                case 0:
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ---------- actions ----------

    private static void addTenant() {
        String name = readString("Tenant name: ");
        String phone = readString("Phone number: ");
        int room = readInt("Room number: ");
        double rent = readDouble("Monthly rent (FCFA): ");

        service.addTenant(new Tenant(name, phone, room, rent));
        System.out.println("Tenant added.");
    }

    private static void removeTenant() {
        int room = readInt("Room number: ");
        service.removeTenant(room);
        System.out.println("Tenant removed.");
    }

    private static void addLightBill() {
        int room = readInt("Room number: ");
        service.findTenant(room); // stops here if the room does not exist
        String month = readString("Month: ");
        double units = readDouble("Units used (kWh): ");

        service.addBill(room, new LightBill(month, units, Rates.LIGHT_RATE_PER_UNIT));
        System.out.println("Light bill added.");
    }

    private static void addWaterBill() {
        int room = readInt("Room number: ");
        service.findTenant(room); // stops here if the room does not exist
        String month = readString("Month: ");
        double units = readDouble("Units used (m3): ");

        service.addBill(room, new WaterBill(month, units, Rates.WATER_RATE_PER_UNIT));
        System.out.println("Water bill added.");
    }

    private static void createRentBills() {
        String month = readString("Month: ");
        int count = service.createRentBills(month);
        System.out.println(count + " rent bill(s) created for " + month + ".");
    }

    private static void payOneBill() {
        int room = readInt("Room number: ");
        reports.showBills(room);
        int billNumber = readInt("Number of the bill to pay: ");

        PaymentMethod method = choosePaymentMethod();
        if (method == null) {
            System.out.println("Invalid payment method.");
            return;
        }

        Bill paidBill = service.payOneBill(room, billNumber, method);
        reports.showReceipt(service.findTenant(room), paidBill);
    }

    private static void payAllBills() {
        int room = readInt("Room number: ");
        service.findTenant(room); // stops here if the room does not exist

        PaymentMethod method = choosePaymentMethod();
        if (method == null) {
            System.out.println("Invalid payment method.");
            return;
        }

        int count = service.payAllBills(room, method);
        if (count == 0) {
            System.out.println("There was nothing to pay.");
        } else {
            System.out.println(count + " bill(s) paid via " + method.getLabel() + ".");
        }
    }

    private static void changeCaretaker(Person user) {
        // only the landlord is allowed to do this
        if (!(user instanceof Landlord)) {
            System.out.println("Only the landlord can change the caretaker.");
            return;
        }

        Landlord theLandlord = (Landlord) user;
        if (theLandlord.getCaretaker() != null) {
            System.out.println("Current caretaker: " + theLandlord.getCaretaker().getName());
        }

        String name = readString("New caretaker's name: ");
        String phone = readString("Phone number: ");
        int room = readInt("Room number: ");
        double rent = readDouble("Monthly rent (FCFA, 0 if none): ");
        double salary = readDouble("Monthly salary (FCFA): ");

        service.changeCaretaker(theLandlord, new Caretaker(name, phone, room, rent, salary));
        System.out.println("Caretaker changed to " + name + ".");
    }

    // shows the payment methods and returns the chosen one (null if the choice is wrong)
    private static PaymentMethod choosePaymentMethod() {
        PaymentMethod[] methods = PaymentMethod.values();
        for (int i = 0; i < methods.length; i++) {
            System.out.println((i + 1) + ". " + methods[i].getLabel());
        }

        int choice = readInt("Payment method: ");
        if (choice < 1 || choice > methods.length) {
            return null;
        }
        return methods[choice - 1];
    }

    // ---------- reading from the keyboard ----------

    private static String readString(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}