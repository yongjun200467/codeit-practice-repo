package example26.StudentManagement;

public class Student {
    private String name;
    private int age;
    private String studentId;
    private int score;

    // ⭐ Main에서 쓰는 생성자와 정확히 일치
    public Student(String name, int age, String studentId, int score) {
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return "이름: " + name +
                ", 나이: " + age +
                ", 학번: " + studentId +
                ", 점수: " + score;
    }
}
