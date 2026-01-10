package example17.람다;

public class LambdaDemo {
    public static void main(String[] args) {
        MyCalculator addLambda = (x, y) -> x + y;
        System.out.println("람다: 3 + 5 = " + addLambda.operate(3,5));
    }
}
