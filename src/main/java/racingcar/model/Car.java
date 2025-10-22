package racingcar.model;

public class Car {

    private static final String INVALID_CAR_NAME = "자동차 이름은 1~5자여야 합니다.";

    private final String name;
    private int position;

    public Car(String name) {
        validation(name);
        this.name = name;
    }

    public void move(RandomNumber randomNumber) {
        if (randomNumber.canMove()) {
            position++;
        }
    }

    private void validation(String name) {
        String n = name.trim();
        if (n.length() > 5 || n.isEmpty()) {
            throw new IllegalArgumentException(INVALID_CAR_NAME);
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

}
