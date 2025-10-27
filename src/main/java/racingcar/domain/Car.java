package racingcar.domain;

public class Car {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_MOVE_CONDITION = 4;

    private String name;
    private int position = 0;

    public Car(String name) {
        this.name = validate(name);
    }

    private String validate(String name) {
        if (name.isBlank() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
        return name;
    }

    public void move(int randomValue) {
        if (randomValue >= MIN_MOVE_CONDITION){
            this.position += 1;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
