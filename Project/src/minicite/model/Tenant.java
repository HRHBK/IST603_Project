package minicite.model;

import java.util.ArrayList;

public class Tenant extends Person {

    private int roomNumber;
    private double monthlyRent;
    private ArrayList<Bill> bills = new ArrayList<Bill>();

    public Tenant(String name, String phoneNumber, int roomNumber, double monthlyRent) {
        super(name, phoneNumber);
        if (roomNumber <= 0) {
            throw new IllegalArgumentException("Room number must be 1 or more.");
        }
        if (monthlyRent < 0) {
            throw new IllegalArgumentException("Rent cannot be negative.");
        }
        this.roomNumber = roomNumber;
        this.monthlyRent = monthlyRent;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getMonthlyRent() {
        return monthlyRent;
    }

    public ArrayList<Bill> getBills() {
        return bills;
    }

    public void addBill(Bill bill) {
        bills.add(bill);
    }

    // true if this tenant already has a bill of this type for this month
    public boolean hasBill(String type, String month) {
        for (Bill b : bills) {
            if (b.getType().equals(type) && b.getMonth().equalsIgnoreCase(month)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasUnpaidBills() {
        for (Bill b : bills) {
            if (!b.isPaid()) {
                return true;
            }
        }
        return false;
    }

    // paid = has at least one bill and none of them is unpaid
    public boolean hasPaidAllBills() {
        return !bills.isEmpty() && !hasUnpaidBills();
    }

    public double getTotalBilled() {
        double total = 0;
        for (Bill b : bills) {
            total = total + b.calculateAmount();
        }
        return total;
    }

    public double getTotalUnpaid() {
        double total = 0;
        for (Bill b : bills) {
            if (!b.isPaid()) {
                total = total + b.calculateAmount();
            }
        }
        return total;
    }

    @Override
    public String getRole() {
        return "Tenant";
    }

    @Override
    public String toString() {
        return super.toString() + ", Room " + roomNumber;
    }
}