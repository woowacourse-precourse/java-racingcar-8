package domain;

public class Car {

    private static final int THRESHOLD_VALUE = 4;

    private final NumberMaker numberMaker;
    private final String name;
    private int moveCount;

    public Car(String name, NumberMaker numberMaker) {
        this.name = name;
        this.moveCount = 0;
        this.numberMaker = numberMaker;
    }

    public void move() {
        int randomNum = numberMaker.getNumber();
        if (randomNum >= THRESHOLD_VALUE) {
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
