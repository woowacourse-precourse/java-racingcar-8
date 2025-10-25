package racingcar.domain;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class Car {
    public Integer getNow() {
        return now;
    }

    private Integer now;
    private final String name;

    public Car(String name) {
        this.name = name;
        this.now = 0;
    }


    public void goOrStop(Integer randomNum) {

    }

    public Integer createRandomNumber() {
        return pickNumberInRange(0, 9);
    }
}
