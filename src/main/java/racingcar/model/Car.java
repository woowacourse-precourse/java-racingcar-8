package racingcar.model;

import racingcar.util.Config;
import racingcar.util.ExceptionMessages;
import racingcar.util.InputValidator;

public class Car {
    private final String name;
    private int moveNumber = 0;

    public Car(String name) {
        String trimmedName = name.trim();
        InputValidator.checkNull(trimmedName, ExceptionMessages.CAR_NAME_NULL);
        InputValidator.checkEmpty(trimmedName, ExceptionMessages.CAR_NAME_EMPTY);
        checkControlCharacter(trimmedName);
        checkMaximumNameLength(trimmedName);
        this.name = trimmedName;
    }

    public void moveForward(int number) {
        boolean conditionSatisfied = checkMoveCondition(number);
        if (conditionSatisfied) {
            this.moveNumber += 1;
        }
    }

    private boolean checkMoveCondition(int number) {
        return number >= Config.CAR_MOVE_CONDITION.get();
    }

    private void checkMaximumNameLength(String name) {
        if (name.length() > Config.MAXIMUM_NAME_LENGTH.get()) {
            throw new IllegalArgumentException(ExceptionMessages.CAR_NAME_LONGER_THAN_MAXIMUM.get());
        }
    }

    private void checkControlCharacter(String name) {
        for (int i = 0; i < name.length(); i++) {
            if (Character.isISOControl(name.charAt(i))) {
                throw new IllegalArgumentException(
                        ExceptionMessages.ERROR.get() + ExceptionMessages.CAR_NAME_CONTAINS_CONTROL_CHARACTER.get());
            }
        }
    }

    public int getMoveNumber() {
        return moveNumber;
    }

    public String getName() {
        return name;
    }
}
