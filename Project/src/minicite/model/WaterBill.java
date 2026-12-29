package minicite.model;

public class WaterBill extends Bill {

    private double unitsUsed;   // cubic metres
    private double ratePerUnit; // FCFA per cubic metre

    public WaterBill(String month, double unitsUsed, double ratePerUnit) {
        super(month);
        if (unitsUsed < 0) {
            throw new IllegalArgumentException("Units used cannot be negative.");
        }
        this.unitsUsed = unitsUsed;
        this.ratePerUnit = ratePerUnit;
    }

    @Override
    public String getType() {
        return "Water";
    }

    @Override
    public double calculateAmount() {
        return unitsUsed * ratePerUnit;
    }
}