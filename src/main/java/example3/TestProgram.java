package example3;

public class TestProgram {
    public static void main(String[] args) {
        Order order = new Order();

        order = new Order("1212", true);
        System.out.println(order.getOrderId());
        System.out.println(order.getIsPaid());

        order.setOrderId("김김김");
        order.setIsPaid(false);

        System.out.println(order.getOrderId());
        System.out.println(order.getIsPaid());
    }
}