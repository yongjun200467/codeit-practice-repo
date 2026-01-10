package example10;

public class PaymentServiceTest {
    public static void main(String[] args) {
        UserAccount account = new UserAccount("ACC12345");
        PaymentService service = new PaymentService();
        account.deposit(10000);
        System.out.println("정상 입금 후 잔액: " + account.getBalance());

        try {
            account.deposit(-5000);
        } catch (IllegalArgumentException e) {
            System.out.println("예외 발생 (음수 입금): " + e.getMessage());
        }
        try {
            account.withdraw(-3000);
        } catch (IllegalArgumentException e ) {
            System.out.println("예외 발생 (음수 출금): " + e.getMessage());
        }
        service.processPayment(account, 5000);
        service.processRefund(account, 2000);
        System.out.println("최종 계좌 잔액: " + account.getBalance());
    }
}
