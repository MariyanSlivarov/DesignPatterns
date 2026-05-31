package University.Strategy;

public class RunningWithJumping implements ArrivalStrategy {

    @Override
    public void arrive() {
        System.out.println("Пристига с тичане и подскачане.");
    }
}