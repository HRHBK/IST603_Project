package minicite.model;

public enum PaymentMethod {

    CASH("Cash"),
    MTN_MOMO("MTN Mobile Money"),
    ORANGE_MONEY("Orange Money");

    private String label;

    PaymentMethod(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}