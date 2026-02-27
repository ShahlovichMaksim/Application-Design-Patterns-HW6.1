import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        IPaymentStrategy card   = new BankCardPayment("4276123456781234");
        IPaymentStrategy paypal = new PayPalPayment("qwerty@gmail.com");
        IPaymentStrategy crypto = new CryptoPayment("1A2b3C4d5E6f7G8h");
        IPaymentStrategy sbp    = new SbpPayment("+7 747 822 92 18");

        Map<String, IPaymentStrategy> methods = new LinkedHashMap<>();
        methods.put("1", card);
        methods.put("2", paypal);
        methods.put("3", crypto);
        methods.put("4", sbp);

        System.out.println("Выберите способ оплаты:");
        System.out.println("  1 - Банковская карта");
        System.out.println("  2 - PayPal");
        System.out.println("  3 - Криптовалюта");
        System.out.println("  4 - Телефон");
        System.out.print("Ваш выбор: ");

        String choice = scanner.nextLine().trim();
        IPaymentStrategy selected = methods.get(choice);

        if (selected == null) {
            System.out.println("Неверный выбор. Используется оплата картой по умолчанию.");
            selected = card;
        }

        PaymentContext context = new PaymentContext(selected);
        context.executePayment(1499.99);

        System.out.println("\n[Смена способа оплаты на PayPal]");
        context.setStrategy(paypal);
        context.executePayment(2750.00);
    }
}