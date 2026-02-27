
public class BankCardPayment implements IPaymentStrategy {
    private final String cardNumber;

    public BankCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("[Банковская карта] Оплата %.2f тг. с карты **** %s%n",
                amount, cardNumber.substring(cardNumber.length() - 4));
    }
}