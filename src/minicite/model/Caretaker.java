package minicite.model;

import minicite.util.CurrencyFormatter;

// a caretaker also lives in the minicite, so it extends Tenant
public class Caretaker extends Tenant {

    private double monthlySalary;

    public Caretaker(String name, String phoneNumber, int roomNumber,
                     double monthlyRent, double monthlySalary) {
        super(name, phoneNumber, roomNumber, monthlyRent);
        this.monthlySalary = monthlySalary;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    @Override
    public String getRole() {
        return "Caretaker";
    }

    @Override
    public String toString() {
        return super.toString() + ", Salary: " + CurrencyFormatter.format(monthlySalary);
    }
}