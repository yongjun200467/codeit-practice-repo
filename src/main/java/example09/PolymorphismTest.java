package example09;

public class PolymorphismTest {
    public  static void main(String[] args) {
        Payment[] payments = {
                new CreditCardPayment(),
                new AccountTransferPayment(),
                new CryptoPayment()
        };

        double[] amounts = {10000, 20000, 30000};

        OrderService service = new OrderService();

        for (int i = 0; i < payments.length; i++) {
            service.processPayment(payments[i], amounts[i]);
        }
    }
}
