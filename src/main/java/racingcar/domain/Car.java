package racingcar.domain;

public class Car {

    final private String name;
    private int position;

    public Car(String name) {
        validateCarNameNotEmpty(name);
        validateCarNameLength(name);
        this.name = name;
        this.position = 0;
    }

    private void validateCarNameLength(String carName) {
        if (carName.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    private void validateCarNameNotEmpty(String carName) {
        if (carName == null || carName.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
    }

    public void move() {
        this.position += 1;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
