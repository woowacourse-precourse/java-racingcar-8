package racingcar.domain;

import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_EMPTY;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_TOO_LONG;

import racingcar.util.StringUtils;

public class Car {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MOVE_THRESHOLD = 4;

    private final String name;
    private int position;

    public static Car of(String name){
        String trimmedName = name.strip();
        validateName(trimmedName);
        return new Car(trimmedName);
    }

    private Car(String name) {
        this.name = name;
        this.position = 0;
    }

    private static void validateName(String trimmedName) {
        validateNotBlank(trimmedName);
        validateLength(trimmedName);
    }

    private static void validateNotBlank(String name){
        if (StringUtils.isBlank(name)){
            throw new IllegalArgumentException(INVALID_CAR_NAME_EMPTY.getMessage());
        }
    }

    private static void validateLength(String name){
        if (name.length() > MAX_NAME_LENGTH){
            throw new IllegalArgumentException(INVALID_CAR_NAME_TOO_LONG.getMessage());
        }
    }

    public void move(int number){
        if (canMove(number)){
            position++;
        }
    }

    private boolean canMove(int number) {
        return number >= MOVE_THRESHOLD;
    }

    @Override
    public String toString() {
        return name  + " : " + "-".repeat(position);
    }
}
