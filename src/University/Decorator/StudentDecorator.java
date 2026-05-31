package University.Decorator;

import University.Student.Student;

public abstract class StudentDecorator implements Student {

    protected Student student;

    public StudentDecorator(Student student) {
        this.student = student;
    }

    @Override
    public void takeExam() {
        student.takeExam();
    }
}