package domain;

public class Car {
    private String name;
    private int moveCount;

    public Car(String name) {
        this.name = name;
        this.moveCount = 0;
    }

    public void move() {
        moveCount++;
    }

    public String getName() {
        return name;
    }

    public String getDistance() {
        StringBuilder distanceMarker = new StringBuilder();
        for (int i = 0; i < moveCount; i++) {
            distanceMarker.append("-");
        }
        return distanceMarker.toString();
    }
}
