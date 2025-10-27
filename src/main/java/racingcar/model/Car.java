package racingcar.model;

public class Car {

    private final String name;
    private int position;

    public Car(String name) {
        this.name = setName(name);
        this.position = 0;
    }

    private String setName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("이름은 빈 문자열이면 안됩니다.");
        } else if (name.length() > 5) {
            throw new IllegalArgumentException("이름은 5글자 이하의 이름이어야 합니다.");
        }

        return name;
    }

    public void move(int number) {
        if (number >= 4) {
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
