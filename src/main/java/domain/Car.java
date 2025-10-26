package domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int MIN_VALUE = 0;
    private static final int RANGE = 9;
    private static final int THRESHOLD_VALUE = 4;

    private final String name;
    private int moveCount;

    public Car(String name) {
        this.name = name;
        this.moveCount = 0;
    }

    public void move() {
        int randomNum = Randoms.pickNumberInRange(MIN_VALUE, RANGE);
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
