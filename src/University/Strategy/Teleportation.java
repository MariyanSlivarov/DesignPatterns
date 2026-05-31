package University.Strategy;

public class Teleportation implements ArrivalStrategy {

    @Override
    public void arrive() {
        System.out.println("Пристига чрез телепортация.");
    }
}
