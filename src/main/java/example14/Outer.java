package example14;

public class Outer {
    private int instanceValues = 200;

    public class Inner {
        public void printInstanceValue() {
            System.out.println("Outer instanceValue: " + instanceValues);
        }
    }
}
