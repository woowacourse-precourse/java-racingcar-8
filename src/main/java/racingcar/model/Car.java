package racingcar.model;

public class Car {

    public static final String INVALID_CAR_NAME = "자동차 이름은 5자 이하만 가능합니다";

    private final String name;
    private int position;

    public Car(String name) {
        validation(name);
        this.name = name;
        this.position = 0;
    }

    public void move(RandomNumber number) {
        if (number.canMove()) {
            position++;
        }
    }

    private void validation(String name) {
        if (name.length() > 5) {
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
