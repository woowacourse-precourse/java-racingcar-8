package racingcar.domain;

import racingcar.support.error.BadInputs;
import racingcar.support.error.ErrorCode;

public class Car {
    private final String name;
    private int position;

    public Car(String name) {
        if (name == null) BadInputs.throwError(ErrorCode.NULL_INPUT);
        if(name.isBlank()||name.length()>5){
            BadInputs.throwError(ErrorCode.INVALID_NAME_RULE);
        }
        this.name = name;
        this.position = 0;
    }

    public void moveFront(boolean canMoveForward) {
        if (canMoveForward) {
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
