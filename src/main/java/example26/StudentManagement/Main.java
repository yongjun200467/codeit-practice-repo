package example26.StudentManagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        while (run) {
            System.out.println("\n=== 메뉴 ===");
            System.out.println("1. 학생 등록");
            System.out.println("2. 학생 삭제");
            System.out.println("3. 학생 목록 보기");
            System.out.println("4. 학생 점수 조회");
            System.out.println("5. 종료");
            System.out.print("선택: ");

            int menu = Integer.parseInt(sc.nextLine());

            switch (menu) {
                case 1:
                    System.out.print("이름: ");
                    String name = sc.nextLine();

                    System.out.print("나이: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("학번: ");
                    String studentId = sc.nextLine();

                    System.out.print("점수: ");
                    int score = Integer.parseInt(sc.nextLine());

                    manager.addStudent(new Student(name, age, studentId, score));
                    break;

                case 2:
                    System.out.print("삭제할 학생 이름: ");
                    manager.removeStudent(sc.nextLine());
                    break;

                case 3:
                    manager.printAllStudents();
                    break;

                case 4:
                    System.out.print("조회할 학생 이름: ");
                    manager.printScore(sc.nextLine());
                    break;

                case 5:
                    run = false;
                    System.out.println("프로그램 종료");
                    break;

                default:
                    System.out.println("1~5중 선택하세요.");
            }
        }
        sc.close();
    }

}
