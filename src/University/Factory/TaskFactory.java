package University.Factory;

public class TaskFactory {

    public static Task createTask(StudentType type) {

        switch (type) {
            case WONDERKID:
                return new FunTask();

            case FITNESS_MANIAC:
                return new ConfusingTask();

            case LUCKY:
                return new EasyTask();

            default:
                throw new IllegalArgumentException();
        }
    }
}
