package racingcar.domain;

public class RacingCar {
    private final RacingCarName name;
    private int distance;
    private final MoveStrategy moveStrategy;

    private RacingCar(RacingCarName name, int distance, MoveStrategy strategy) {
        this.name = name;
        this.distance = distance;
        this.moveStrategy = strategy;
    }

    public static RacingCar from(String name, MoveStrategy strategy) {
        RacingCarName racingCarName = RacingCarName.from(name);
        return new RacingCar(racingCarName, 0, strategy);
    }

    public void move() {
        if (moveStrategy.shouldMove()) {
            distance += 1;
        }
    }

    public RacingCarName showCarName() {
        return name;
    }

    public int showMoveDistance() {
        return distance;
    }
}
