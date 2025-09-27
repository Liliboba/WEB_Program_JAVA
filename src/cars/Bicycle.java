package cars;

public class Bicycle implements Movable {
    private String model;
    private int distanceTraveled;

    public Bicycle(String model, int distanceTraveled) {
        this.model = model;
        this.distanceTraveled = distanceTraveled;
    }

    @Override
    public void move(int distance) {
        distanceTraveled += distance;
        System.out.println(model + " проехал " + distance + " км. Всего проехано: " + distanceTraveled);
    }
}