package racingcar.model;

public class Car {
    private static final int CAR_NAME_LENGTH_MAX = 5;

    private final String name;
    private int position;

    public Car(final String name) {
        validateCarNameIsNull(name);
        validateCarNameLength(name);

        this.name = name;
        this.position = 0;
    }

    private void validateCarNameIsNull(final String carName) {
        if(carName == null || carName.isBlank()) {
            throw new IllegalArgumentException("자동차 이름에 공백은 안돼요.");
        }
    }

    private void validateCarNameLength(final String carName) {
        if(carName.length() > CAR_NAME_LENGTH_MAX) {
            throw new IllegalArgumentException("자동차 이름은 5글자 이하로만 가능해요.");
        }
    }
}
