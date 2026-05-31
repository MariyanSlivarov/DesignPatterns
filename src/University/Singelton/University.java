package University.Singelton;

import University.Student.Student;

public class University {

    private static University instance;

    private University() {
    }

    public static University getInstance() {
        if (instance == null) {
            instance = new University();
        }
        return instance;
    }

    public void conductExam(Student student) {
        System.out.println("\n=== Контролно ===");
        student.takeExam();
    }
}
