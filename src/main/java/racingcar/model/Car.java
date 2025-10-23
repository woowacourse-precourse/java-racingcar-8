package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.exception.ExceptionMessage;

public class Car {

    private final String name;
    private Integer forwardCount;

    public Car(String name) {
        validate(name);
        this.name = name;
        this.forwardCount = 0;
    }

    public String getName() {
        return name;
    }

    public Integer getForwardCount() {
        return forwardCount;
    }

    public void forward() {
        int randomNum = Randoms.pickNumberInRange(0, 9);
        if (randomNum >= 4) {
            forwardCount++;
        }
    }

    private void validate(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(ExceptionMessage.CAR_NAME_BLANK);
        }

        if (name.length() > 5) {
            throw new IllegalArgumentException(ExceptionMessage.CAR_NAME_TOO_LONG);
        }
    }
}
