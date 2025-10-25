package racingcar.domain;

public class Car {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_MOVE_CONDITION = 4;

    private String name;
    private int move = 0;

    public Car(String name) {
        this.name = validate(name);
    }

    private String validate(String name) {
        if (name.isBlank() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
        return name;
    }

    public void addMove(int randomValue) {
        if (randomValue >= MIN_MOVE_CONDITION){
            this.move += 1;
        }
    }

    public String getName() {
        return name;
    }

    public int getMove() {
        return move;
    }
}
