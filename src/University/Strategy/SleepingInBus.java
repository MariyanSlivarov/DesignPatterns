package University.Strategy;

public class SleepingInBus implements ArrivalStrategy {

    @Override
    public void arrive() {
        System.out.println("Пристига след спане в автобус.");
    }
}
