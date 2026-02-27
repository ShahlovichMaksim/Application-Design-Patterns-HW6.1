
public class PaymentContext {
    private IPaymentStrategy strategy;

    public PaymentContext(IPaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(IPaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(double amount) {
        if (strategy == null) {
            System.out.println("Способ оплаты не выбран!");
            return;
        }
        strategy.pay(amount);
    }
}