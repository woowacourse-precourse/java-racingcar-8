package racingcar;

public class Car {

    private final String name;
    private int position = 0;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    private void validateName(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1~5자 여야 합니다.");
        }

        if (!name.matches("[A-Za-z0-9 ]+")) {
            throw new IllegalArgumentException("자동차 이름은 영어와 숫자, 그 사이 공백만 사용할 수 있습니다.");
        }
    }

    public void moveCar(MovableChecker check) {
        if (check.isMovable()) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public String getTrack() {
        return "-".repeat(position);
    }
}
