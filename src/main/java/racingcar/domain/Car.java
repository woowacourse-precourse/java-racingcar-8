package racingcar.domain;

public class Car {

    public static final int CAR_NAME_MAX_LENGTH = 5;

    private final String name;
    private int mileage;

    public Car(String name) {
        validateCarName(name);
        this.name = name;
        mileage = 0;
    }

    private void validateCarName(String carName) {
        if (carName.length() > CAR_NAME_MAX_LENGTH || carName.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 유효하지 않습니다.");
        }
    }

    public int moveForward() {
        return ++mileage;
    }

}
