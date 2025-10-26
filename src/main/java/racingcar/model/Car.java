package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.constants.ErrorConstants;
import racingcar.constants.GameConstants;
import racingcar.constants.OutputConstants;

public class Car {
    private final String name;
    private int position;

    public Car(final String name) {
        validateName(name);
        this.name = name;
        this.position = 0;
    }

    private void validateName(final String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(ErrorConstants.INVALID_CAR_NAME_ERROR.getErrorMessage());
        }
        if (name.length() > GameConstants.MAX_CAR_NAME_LENGTH.getValue()) {
            throw new IllegalArgumentException(ErrorConstants.CAR_NAME_TOO_LONG_ERROR.getErrorMessage());
        }
    }

    public void move() {
        final int randomValue = Randoms.pickNumberInRange(
                GameConstants.MIN_RANDOM_VALUE.getValue(),
                GameConstants.MAX_RANDOM_VALUE.getValue());
        if (randomValue >= GameConstants.MOVING_THRESHOLD.getValue()) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public String getPositionString() {
        return OutputConstants.POSITION_MARK.getValue().repeat(position);
    }

    public String getStatusString() {
        return name + OutputConstants.CAR_STATUS_SEPARATOR.getValue() + getPositionString();
    }
}
