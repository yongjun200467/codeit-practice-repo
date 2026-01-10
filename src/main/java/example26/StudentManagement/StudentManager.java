package example26.StudentManagement;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StudentManager {
    private List<Student> students;
    private Set<String> studentNames;

    public StudentManager() {
        students = new ArrayList<>();
        studentNames = new HashSet<>();
    }

    public void addStudent(Student student) {
        if (studentNames.contains(student.getName())) {
            System.out.println("[Error] 이미 존재하는 학생 이름입니다.");
            return;
        }
        students.add(student);
        studentNames.add(student.getName());
        System.out.println("[Info] 새로운 학생이 등록되었습니다: " + student);
    }

    public void removeStudent(String name) {
        Student target = null;
        for (Student s : students) {
            if (s.getName().equals(name)) {
                target = s;
                break;
            }
        }
        if (target != null) {
            students.remove(target);
            studentNames.remove(name);
            System.out.println("[Info] 학생이 삭제되었습니다: " + name);
        } else {
            System.out.println("[Error] 해당 이름의 학생을 찾을 수 없습니다.");
        }
    }

    public void printAllStudents() {
        System.out.println("=== 학생 목록 ===");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void printScore(String name) {
        for (Student s : students) {
            if (s.getName().equals(name)) {
                System.out.println("[Info] " + name + "의 점수: " + s.getScore());
                return;
            }
        }
        System.out.println("[Error] 점수를 찾을 수 없습니다.");
    }
}