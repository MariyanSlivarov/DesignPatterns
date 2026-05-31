package University.Decorator;

import University.Student.Student;

public class Telepathy extends StudentDecorator {

    public Telepathy(Student student) {
        super(student);
    }

    @Override
    public void takeExam() {
        super.takeExam();
        System.out.println("Суперсила: Телепатия");
    }
}
