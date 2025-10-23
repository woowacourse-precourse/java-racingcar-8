package racingcar.entity;

public class RacingCar {

    private String name;
    private int moveCount;

    public RacingCar create(String name) {
        return new RacingCar(name, 0);
    }

    private RacingCar(String name, int moveCount) {
        this.name = name;
        this.moveCount = moveCount;
    }
}
