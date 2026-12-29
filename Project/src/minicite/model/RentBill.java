package minicite.model;

public class RentBill extends Bill {

    private double monthlyRent;

    public RentBill(String month, double monthlyRent) {
        super(month);
        if (monthlyRent < 0) {
            throw new IllegalArgumentException("Rent cannot be negative.");
        }
        this.monthlyRent = monthlyRent;
    }

    @Override
    public String getType() {
        return "Rent";
    }

    @Override
    public double calculateAmount() {
        return monthlyRent;
    }
}