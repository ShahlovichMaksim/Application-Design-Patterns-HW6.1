
public class SbpPayment implements IPaymentStrategy {
    private final String phone;

    public SbpPayment(String phone) {
        this.phone = phone;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("[СБП] Оплата %.2f тг. на номер %s%n", amount, phone);
    }
}