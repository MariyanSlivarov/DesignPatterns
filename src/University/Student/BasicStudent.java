package University.Student;

import University.Factory.*;
import University.Strategy.ArrivalStrategy;

public class BasicStudent implements Student {

    private StudentType type;
    private ArrivalStrategy strategy;

    public BasicStudent(StudentType type,
                        ArrivalStrategy strategy) {

        this.type = type;
        this.strategy = strategy;
    }

    @Override
    public void takeExam() {

        strategy.arrive();

        Task task = TaskFactory.createTask(type);

        System.out.println("Контролното започва...");
        task.solve();
    }
}