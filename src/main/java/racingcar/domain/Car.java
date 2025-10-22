package racingcar.domain;

import racingcar.util.RandomNumberGenerator;

public class Car {
    private final String name;
    private int position;

    public Car(String name) {
        validateName(name);
        this.name = name;
        this.position = 0;
    }

    public void move() {
        if (RandomNumberGenerator.generate() >= 4) {
            this.position++;
        }
    }

    public String getName() {
        return this.name;
    }

    public int getPosition() {
        return this.position;
    }

    private void validateName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("[ERROR] 자동차의 이름은 필수 항목입니다.");
        }

        if (name.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 자동차의 이름이 입력되지 않았습니다.");
        }

        if (name.length() > 5) {
            throw new IllegalArgumentException("[ERROR] 자동차의 이름은 5자를 초과할 수 없습니다.");
        }
    }
}
