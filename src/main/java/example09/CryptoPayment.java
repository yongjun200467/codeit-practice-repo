package example09;

public class CryptoPayment implements Payment {
    public void pay(double amount) {
        System.out.println("크립토 결제" + amount + "원 완료");
    }
}
