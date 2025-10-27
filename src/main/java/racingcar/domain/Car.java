package racingcar.domain;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        if (name == null || name.isBlank() || name.trim().length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1~5자 이내여야 합니다.");
        }
        this.name = name.trim();
    }

    public void move(int randomNumber) {
        if (randomNumber < 0 || randomNumber > 9) {
            throw new IllegalArgumentException("랜덤 숫자는 0에서 9 사이여야 합니다.");
        }
        if (randomNumber >= 4) {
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
