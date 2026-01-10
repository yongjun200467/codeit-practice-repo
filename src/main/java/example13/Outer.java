package example13;

public class Outer {
    private static int staticValue = 100;
    private int instanceValue = 50;
    public static class StaticNested {
        public void printValues() {
            System.out.println("Outer.staticValue: " + staticValue);
            // System.out.println(instanceValue); // 컴파일 에러
        }
    }
}
