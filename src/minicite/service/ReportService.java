package minicite.service;

import java.util.ArrayList;

import minicite.model.Bill;
import minicite.model.Tenant;
import minicite.util.CurrencyFormatter;

// This class only shows information on the screen.
// It asks BillService for the data.
public class ReportService {

    private BillService billService;

    public ReportService(BillService billService) {
        this.billService = billService;
    }

    // shows the bills of one tenant, with numbers so that one bill can be chosen
    public void showBills(int roomNumber) {
        Tenant tenant = billService.findTenant(roomNumber);
        ArrayList<Bill> bills = tenant.getBills();

        System.out.println("--- Bills for Room " + roomNumber
                + " (" + tenant.getName() + ") ---");

        if (bills.isEmpty()) {
            System.out.println("No bills yet.");
            return;
        }

        for (int i = 0; i < bills.size(); i++) {
            Bill b = bills.get(i);
            String status = "UNPAID";
            if (b.isPaid()) {
                status = "PAID via " + b.getPaymentMethod().getLabel();
            }
            System.out.println((i + 1) + ". " + b.getMonth() + " " + b.getType()
                    + " bill: " + CurrencyFormatter.format(b.calculateAmount())
                    + " [" + status + "]");
        }
        System.out.println("Total unpaid: " + CurrencyFormatter.format(tenant.getTotalUnpaid()));
    }

    public void showPaymentHistory(int roomNumber) {
        Tenant tenant = billService.findTenant(roomNumber);

        System.out.println("--- Payment history for Room " + roomNumber
                + " (" + tenant.getName() + ") ---");

        boolean found = false;
        for (Bill b : tenant.getBills()) {
            if (b.isPaid()) {
                System.out.println(b.getMonth() + " " + b.getType() + " bill: "
                        + CurrencyFormatter.format(b.calculateAmount())
                        + " - paid via " + b.getPaymentMethod().getLabel()
                        + " on " + b.getPaymentDate());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No payments yet.");
        }
    }

    public void showReceipt(Tenant tenant, Bill bill) {
        System.out.println();
        System.out.println("=========== RECEIPT ===========");
        System.out.println("Tenant   : " + tenant.getName() + " (Room " + tenant.getRoomNumber() + ")");
        System.out.println("Bill     : " + bill.getMonth() + " " + bill.getType() + " bill");
        System.out.println("Amount   : " + CurrencyFormatter.format(bill.calculateAmount()));
        System.out.println("Paid via : " + bill.getPaymentMethod().getLabel());
        System.out.println("Date     : " + bill.getPaymentDate());
        System.out.println("===============================");
    }

    public void showAllTenants() {
        System.out.println("--- All tenants ---");
        ArrayList<Tenant> tenants = billService.getAllTenants();

        if (tenants.isEmpty()) {
            System.out.println("No tenants registered.");
        }
        for (Tenant t : tenants) {
            System.out.println(t);
        }
    }

    public void showSearchResults(String text) {
        System.out.println("--- Tenants matching \"" + text + "\" ---");
        ArrayList<Tenant> found = billService.searchByName(text);

        if (found.isEmpty()) {
            System.out.println("No tenant found with that name.");
        }
        for (Tenant t : found) {
            System.out.println(t);
        }
    }

    public void showPaidTenants() {
        System.out.println("--- Tenants who have paid all bills ---");
        boolean found = false;

        for (Tenant t : billService.getAllTenants()) {
            if (t.hasPaidAllBills()) {
                System.out.println("Room " + t.getRoomNumber() + " - " + t.getName());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Nobody has paid yet.");
        }
    }

    public void showUnpaidTenants() {
        System.out.println("--- Tenants with unpaid bills ---");
        boolean found = false;

        for (Tenant t : billService.getAllTenants()) {
            if (t.hasUnpaidBills()) {
                System.out.println("Room " + t.getRoomNumber() + " - " + t.getName()
                        + " owes " + CurrencyFormatter.format(t.getTotalUnpaid()));
                found = true;
            }
        }
        if (!found) {
            System.out.println("Everyone is up to date.");
        }
    }

    public void showTotals() {
        double billed = 0;
        double unpaid = 0;

        for (Tenant t : billService.getAllTenants()) {
            billed = billed + t.getTotalBilled();
            unpaid = unpaid + t.getTotalUnpaid();
        }

        System.out.println("--- Bill totals ---");
        System.out.println("Total billed: " + CurrencyFormatter.format(billed));
        System.out.println("Total paid:   " + CurrencyFormatter.format(billed - unpaid));
        System.out.println("Total unpaid: " + CurrencyFormatter.format(unpaid));
    }

    public void showMonthlySummary(String month) {
        int billCount = 0;
        double billed = 0;
        double collected = 0;

        for (Tenant t : billService.getAllTenants()) {
            for (Bill b : t.getBills()) {
                if (b.getMonth().equalsIgnoreCase(month)) {
                    billCount++;
                    billed = billed + b.calculateAmount();
                    if (b.isPaid()) {
                        collected = collected + b.calculateAmount();
                    }
                }
            }
        }

        System.out.println("--- Summary for " + month + " ---");
        if (billCount == 0) {
            System.out.println("No bills found for this month.");
            return;
        }
        System.out.println("Bills issued:    " + billCount);
        System.out.println("Total billed:    " + CurrencyFormatter.format(billed));
        System.out.println("Total collected: " + CurrencyFormatter.format(collected));
        System.out.println("Still unpaid:    " + CurrencyFormatter.format(billed - collected));
    }
}