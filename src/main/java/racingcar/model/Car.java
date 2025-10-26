package racingcar.model;

import java.util.Objects;

public class Car {

    private static final String CAR_NAME_PATTERN = "^[a-zA-Z가-힣]+$";
    private static final int MAXIMUM_CAR_NAME_LENGTH = 5;
    private static final int MOVING_THRESHOLD = 4;

    private final String name;
    private int position;

    private Car(String name) {
        validateCarName(name);
        this.name = name;
        this.position = 0;
    }

    public static Car from(String name) {
        validateCarName(name);
        return new Car(name);
    }

    private static void validateCarName(String name) {
        validateNameIsNotBlank(name);
        validateNameLength(name);
        validateNamePattern(name);
    }

    private static void validateNameIsNotBlank(String name) {
        if (Objects.isNull(name) || name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 공백이거나 비어있을 수 없습니다.");
        }
    }

    private static void validateNameLength(String name) {
        if (name.length() > MAXIMUM_CAR_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
        }
    }

    private static void validateNamePattern(String name) {
        if (!name.matches(CAR_NAME_PATTERN)) {
            throw new IllegalArgumentException("자동차 이름은 한글 또는 알파벳만 사용 가능합니다. (특수문자, 숫자, 공백 포함 불가)");
        }
    }

    public void tryMove(int randomNumber) {
        if (randomNumber >= MOVING_THRESHOLD) {
            this.position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
