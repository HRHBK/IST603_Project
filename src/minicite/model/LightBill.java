package minicite.model;

public class LightBill extends Bill {

    private double unitsUsed;   // kWh
    private double ratePerUnit; // FCFA per kWh

    public LightBill(String month, double unitsUsed, double ratePerUnit) {
        super(month);
        if (unitsUsed < 0) {
            throw new IllegalArgumentException("Units used cannot be negative.");
        }
        this.unitsUsed = unitsUsed;
        this.ratePerUnit = ratePerUnit;
    }

    @Override
    public String getType() {
        return "Light";
    }

    @Override
    public double calculateAmount() {
        return unitsUsed * ratePerUnit;
    }
}