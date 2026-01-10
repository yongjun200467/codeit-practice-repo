package example111;

import java.util.Arrays;
import java.util.List;

public class InstanceMethodRefDemo {
    public void prinString(String s) {
        System.out.println("String: " + s);
    }

    public static void main(String[] args) {
        InstanceMethodRefDemo demo = new InstanceMethodRefDemo();
        List<String> list = Arrays.asList("Apple", "Banana", "Cherry");

        list.forEach(demo::prinString);
    }
}
