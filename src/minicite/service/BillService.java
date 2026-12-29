package minicite.service;

import java.util.ArrayList;

import minicite.exception.RoomNotFoundException;
import minicite.model.Bill;
import minicite.model.Caretaker;
import minicite.model.Landlord;
import minicite.model.PaymentMethod;
import minicite.model.RentBill;
import minicite.model.Tenant;

// This class does the work: it keeps the tenants and changes their bills.
// It does not print anything (printing is done by ReportService).
public class BillService {

    private ArrayList<Tenant> tenants = new ArrayList<Tenant>();

    public void addTenant(Tenant tenant) {
        for (Tenant t : tenants) {
            if (t.getRoomNumber() == tenant.getRoomNumber()) {
                throw new IllegalArgumentException(
                        "Room " + tenant.getRoomNumber() + " is already occupied.");
            }
        }
        tenants.add(tenant);
    }

    public void removeTenant(int roomNumber) {
        Tenant tenant = findTenant(roomNumber);

        if (tenant instanceof Caretaker) {
            throw new IllegalArgumentException(
                    "Use 'Change caretaker' to replace the caretaker.");
        }
        if (tenant.hasUnpaidBills()) {
            throw new IllegalArgumentException(
                    tenant.getName() + " still has unpaid bills.");
        }
        tenants.remove(tenant);
    }

    public Tenant findTenant(int roomNumber) {
        for (Tenant t : tenants) {
            if (t.getRoomNumber() == roomNumber) {
                return t;
            }
        }
        throw new RoomNotFoundException(roomNumber);
    }

    // finds every tenant whose name contains the text (capital letters do not matter)
    public ArrayList<Tenant> searchByName(String text) {
        ArrayList<Tenant> found = new ArrayList<Tenant>();
        for (Tenant t : tenants) {
            if (t.getName().toLowerCase().contains(text.toLowerCase())) {
                found.add(t);
            }
        }
        return found;
    }

    // gives a copy of the list so other classes cannot damage the real one
    public ArrayList<Tenant> getAllTenants() {
        return new ArrayList<Tenant>(tenants);
    }

    public void addBill(int roomNumber, Bill bill) {
        Tenant tenant = findTenant(roomNumber);

        if (tenant.hasBill(bill.getType(), bill.getMonth())) {
            throw new IllegalArgumentException(tenant.getName() + " already has a "
                    + bill.getType() + " bill for " + bill.getMonth() + ".");
        }
        tenant.addBill(bill);
    }

    // creates a rent bill for every tenant who pays rent; returns how many were created
    public int createRentBills(String month) {
        int count = 0;
        for (Tenant t : tenants) {
            if (t.getMonthlyRent() > 0 && !t.hasBill("Rent", month)) {
                t.addBill(new RentBill(month, t.getMonthlyRent()));
                count++;
            }
        }
        return count;
    }

    // pays one bill (billNumber starts from 1, as shown on the screen)
    public Bill payOneBill(int roomNumber, int billNumber, PaymentMethod method) {
        Tenant tenant = findTenant(roomNumber);

        if (billNumber < 1 || billNumber > tenant.getBills().size()) {
            throw new IllegalArgumentException("There is no bill number " + billNumber + ".");
        }

        Bill bill = tenant.getBills().get(billNumber - 1);
        if (bill.isPaid()) {
            throw new IllegalArgumentException("That bill is already paid.");
        }
        bill.markAsPaid(method);
        return bill;
    }

    // pays all unpaid bills of a tenant; returns how many bills were paid
    public int payAllBills(int roomNumber, PaymentMethod method) {
        Tenant tenant = findTenant(roomNumber);
        int count = 0;
        for (Bill b : tenant.getBills()) {
            if (!b.isPaid()) {
                b.markAsPaid(method);
                count++;
            }
        }
        return count;
    }

    // only a Landlord can be given to this method, so only the landlord can change the caretaker
    public void changeCaretaker(Landlord landlord, Caretaker newCaretaker) {
        Caretaker oldCaretaker = landlord.getCaretaker();
        int newRoom = newCaretaker.getRoomNumber();

        // the new caretaker needs a free room (or the room of the old caretaker)
        for (Tenant t : tenants) {
            if (t.getRoomNumber() == newRoom && t != oldCaretaker) {
                throw new IllegalArgumentException("Room " + newRoom + " is already occupied.");
            }
        }

        // the old caretaker leaves, so he or she must not owe anything
        if (oldCaretaker != null && oldCaretaker.hasUnpaidBills()) {
            throw new IllegalArgumentException(oldCaretaker.getName()
                    + " still has unpaid bills. Record the payment first.");
        }

        if (oldCaretaker != null) {
            tenants.remove(oldCaretaker);
        }
        tenants.add(newCaretaker);
        landlord.setCaretaker(newCaretaker);
    }
}