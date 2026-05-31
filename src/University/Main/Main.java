package University.Main;

import University.Decorator.*;
import University.Factory.StudentType;
import University.Singelton.University;
import University.Strategy.*;
import University.Student.*;

public class Main {

    public static void main(String[] args) {

        University university = University.getInstance();

        Student wonderkid =
                new SuperConcentration(
                        new BasicStudent(
                                StudentType.WONDERKID,
                                new Teleportation()));

        Student fitness =
                new FastWriting(
                        new BasicStudent(
                                StudentType.FITNESS_MANIAC,
                                new RunningWithJumping()));

        Student lucky =
                new Telepathy(
                        new BasicStudent(
                                StudentType.LUCKY,
                                new SleepingInBus()));

        university.conductExam(wonderkid);
        university.conductExam(fitness);
        university.conductExam(lucky);
    }
}
