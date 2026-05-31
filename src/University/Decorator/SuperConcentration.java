package University.Decorator;

import University.Student.Student;

public class SuperConcentration extends StudentDecorator {

    public SuperConcentration(Student student) {
        super(student);
    }

    @Override
    public void takeExam() {
        super.takeExam();
        System.out.println("Суперсила: Свръхконцентрация");
    }
}
