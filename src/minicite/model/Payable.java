package minicite.model;

public interface Payable {

    void markAsPaid(PaymentMethod method);

    boolean isPaid();

    PaymentMethod getPaymentMethod();
}