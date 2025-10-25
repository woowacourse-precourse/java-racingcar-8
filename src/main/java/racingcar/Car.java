package racingcar;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class Car {

    private String name;

    private Integer position;

    public Car(String name) {
        this.position = 0;
        this.name = name;
    }

    public void moveIfPossible() {
        int picked = pickNumberInRange(0, 9);

        if (picked >= 4) {
            position++;
        }

    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
