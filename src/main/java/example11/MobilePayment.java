package example11;

public class MobilePayment implements Payment {
    public void pay(double amount) {
        System.out.println("모바일 결제: " + amount + "원");
    }
}
