package racingcar.domain;

public class Car {
    private static final int MIN_FORWARD_NUMBER = 4;
    private final String name;
    private int position = 0;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank() || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1~5자여야 합니다.");
        }
    }

    public void move(int randomNumber) {
        if (randomNumber >= MIN_FORWARD_NUMBER) {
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
