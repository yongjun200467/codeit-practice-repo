package example11;

public class PaymentProcessorTest {
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        Payment[] payments = new Payment[]{
                new CreditCardPayment(),
                new AccountTransferPayment(),
                new MobilePayment()
        };
        double[] amounts = new double[]{15000.0, 32000.0, 8900.0};
        for (int i = 0; i < payments.length; i++) {
            paymentProcessor.pay(payments[i], amounts[i]);
        }
    }
}
