package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private final String name;
    private Integer roundCount;
    private Integer movedDistance;

    public Car(String name, Integer roundCount, Integer movedDistance) {
        this.name = name;
        this.roundCount = roundCount;
        this.movedDistance = movedDistance;
    }

    public void printCarStatus() {
        System.out.println(this.name + " : " + "-".repeat(this.movedDistance));
    }

    public void move() {
        checkMovable();
        int distance = Randoms.pickNumberInRange(0, 9);
        if (distance >= 4) {
            this.movedDistance += 1;
            this.roundCount -= 1;
        }
    }

    private void checkMovable() {
        if (this.roundCount <= 0) {
            throw new IllegalArgumentException();
        }
    }

    public Integer getMovedDistance() {
        return movedDistance;
    }

    public String getName() {
        return name;
    }
}
