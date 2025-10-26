package racingcar.domain;

public class Car {

    private int position = 0;
    private final String name;

    public int position() {
        return position;
    }

    public String name() {
        return name;
    }

    public Car(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }

        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 초과할 수 없습니다.");
        }

        this.name = name;
    }

    public void move(int randomNumber) {
        if (randomNumber >= 4) {
            position++;
        }
    }


}
