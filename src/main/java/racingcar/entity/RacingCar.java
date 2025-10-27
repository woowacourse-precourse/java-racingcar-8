package racingcar.entity;

import java.util.Objects;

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

    public void move(){
        this.moveCount++;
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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof RacingCar racingCar)) {
            return false;
        }
        return Objects.equals(name, racingCar.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
