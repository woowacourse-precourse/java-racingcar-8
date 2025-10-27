package racingcar.entity;

import racingcar.Config;
import racingcar.exception.CarNameValidationGlobalError;
import racingcar.exception.ExceptionUtil;

public class Car {
    final private String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
        validate(name);
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move(int randomNumber) {
        if(randomNumber >= Config.MOVE_MINIMUM_VALUE.getValue()) {
            this.position++;
        }
    }

    private void validate(String name) {
        if(name == null) {
            ExceptionUtil.throwIllegalArgumentException(CarNameValidationGlobalError.NAME_NULL);
        } else if(name.isEmpty()) {
            ExceptionUtil.throwIllegalArgumentException(CarNameValidationGlobalError.NAME_EMPTY);
        } else if(name.length() > 5) {
            ExceptionUtil.throwIllegalArgumentException(CarNameValidationGlobalError.NAME_TOO_LONG);
        } else if(name.contains(" ")) {
            ExceptionUtil.throwIllegalArgumentException(CarNameValidationGlobalError.NAME_CONTAINS_SPACE);
        }
    }
}
