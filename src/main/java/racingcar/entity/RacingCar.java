package racingcar.entity;

public class RacingCar {

    private final static int MAX_NAME_LENGTH = 5;

    private String name;
    private int moveCount;

    public static RacingCar create(String name) {
        return new RacingCar(name, 0);
    }

    public String getName() {
        return name;
    }

    public int getMoveCount() {
        return moveCount;
    }

    private RacingCar(String name, int moveCount) {
        validName(name);

        this.name = name;
        this.moveCount = moveCount;
    }

    private void validName(String name) {
        if (name == null
            || name.isEmpty()
            || name.length() > MAX_NAME_LENGTH){
            throw new IllegalArgumentException("invalid name " + name);
        }
    }
}
