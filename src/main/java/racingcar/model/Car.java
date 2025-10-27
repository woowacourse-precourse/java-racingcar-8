package racingcar.model;

public class Car {

    private String name;
    private int dist;

    public Car(String name, int dist) {
        this.name = name;
        this.dist = dist;
    }

    public String getName() {
        return this.name;
    }

    public int getDist() {
        return this.dist;
    }

    public void move() {
        // 전진시키기
    }
}
