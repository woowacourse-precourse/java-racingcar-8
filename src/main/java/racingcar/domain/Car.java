package racingcar.domain;

public class Car {

    private final String name;
    private int currentPosition;

    public Car(String name) {
        validateCarName(name);
        this.name = name;
        currentPosition = 0;
    }

    public String getName() { return this.name; }

    public int getCurrentPosition() {
        return this.currentPosition;
    }

    public void moveForward() {
        this.currentPosition++;
    }

    private void validateCarName(String carName) {
        if (carName == null || carName.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }

        if (carName.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
        }
    }

}
