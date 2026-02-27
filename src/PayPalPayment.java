
public class PayPalPayment implements IPaymentStrategy {
    private final String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("[PayPal] Оплата %.2f тг. через аккаунт %s%n", amount, email);
    }
}