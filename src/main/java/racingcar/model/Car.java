package racingcar.model;

public class Car {
    private String name;
    private int position = 0;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    public void validateName(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("이름을 입력해주세요.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("이름은 5자 이내여야 합니다.");
        }
    }

    public void move(int randomNum) {
        if (randomNum >= 4) position++;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
