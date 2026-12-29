package minicite.model;

import java.time.LocalDate;

public abstract class Bill implements Payable {

    private String month;
    private boolean paid;
    private PaymentMethod paymentMethod;
    private String paymentDate;

    public Bill(String month) {
        this.month = month;
        this.paid = false;
    }

    public String getMonth() {
        return month;
    }

    // each kind of bill gives its own type and its own amount
    public abstract String getType();

    public abstract double calculateAmount();

    @Override
    public void markAsPaid(PaymentMethod method) {
        this.paid = true;
        this.paymentMethod = method;
        this.paymentDate = LocalDate.now().toString();
    }

    @Override
    public boolean isPaid() {
        return paid;
    }

    @Override
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentDate() {
        return paymentDate;
    }
}