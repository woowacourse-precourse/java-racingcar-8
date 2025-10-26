package domain;

public class Car {
    private final String name;
    private int moveCount;
    private final Random random;

    public Car(String name, Random random) {
        this.name = name;
        this.moveCount = 0;
        this.random = random;
    }

    public void move() {
        int randomNum = random.getRandomNumber();
        if (randomNum >= 4) {
            moveCount++;
        }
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
