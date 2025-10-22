package racingcar;

public class Car {

    private static final int MAX_NAME_LENGTH = 5;

    private String name;
    private int move = 0;

    public Car(String name) {
        this.name = validate(name);
    }

    private String validate(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
        return name;
    }

    public void addMove() {
        this.move += 1;
    }

    public String getName() {
        return name;
    }

    public int getMove() {
        return move;
    }
}
