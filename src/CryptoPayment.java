
public class CryptoPayment implements IPaymentStrategy {
    private final String walletAddress;
    private static final double BTC_RATE = 68_900.0;

    public CryptoPayment(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public void pay(double amount) {
        double btc = amount / BTC_RATE;
        System.out.printf("[Криптовалюта] Оплата %.2f тг. (≈ %.8f BTC) на кошелёк %s%n",
                amount, btc, walletAddress);
    }
}