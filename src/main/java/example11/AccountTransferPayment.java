package example11;

public class AccountTransferPayment implements Payment {
    public void pay(double amount) {
        System.out.println("계좌이체 결제: " + amount + "원");
    }
}

