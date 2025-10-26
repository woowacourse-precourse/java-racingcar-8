package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private String name;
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
        int distance = Randoms.pickNumberInRange(0, 9);
        if (distance >= 4) {
            this.movedDistance += 1;
            this.roundCount -= 1;
        }
    }

    public Integer getMovedDistance() {
        return movedDistance;
    }

    public String getName() {
        return name;
    }
}
