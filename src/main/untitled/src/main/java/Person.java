public class Person {
    String name;
    int age;
    static int PersonCount = 0;
    public void introduce () {
        System.out.println("이름: " + name);
        System.out.println("나이: " + age);
    }
    public static void main(String[] args){
            Person person = new Person();
            person.name = "철수";
            person.age = 20;
            person.introduce();
    }
}
