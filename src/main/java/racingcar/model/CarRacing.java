package racingcar.model;

public class CarRacing {
    private final Cars cars;
    private final Rounds rounds;
    private final MoveStrategy moveStrategy;

    public CarRacing(final Cars cars, final Rounds rounds, final MoveStrategy moveStrategy) {
        this.cars = cars;
        this.rounds = rounds;
        this.moveStrategy = moveStrategy;
    }

    public void start() {
        while (rounds.next()) {
            cars.raceRound(moveStrategy);
        }
    }
}
