package example18.익명클래스활용예시;

public class AnonymousClassDemo {
    public static void main(String[] args) {
        AbstractTask customTask = new AbstractTask() {
            @Override
            public void execute() {
                System.out.println("추상 클래스의 execute() 구현부");
            }
            @Override
            public void start() {
                System.out.println("Task 시작 변경");
            }
        };
        customTask.start();
        customTask.execute();
    }

}
