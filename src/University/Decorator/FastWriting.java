package University.Decorator;

import University.Student.Student;

public class FastWriting extends StudentDecorator {

    public FastWriting(Student student) {
        super(student);
    }

    @Override
    public void takeExam() {
        super.takeExam();
        System.out.println("Суперсила: Бързопис");
    }
}
