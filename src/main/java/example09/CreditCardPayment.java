package example09;

public class CreditCardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("신용카드 결제: " + amount + "원 완료");
    }
}
