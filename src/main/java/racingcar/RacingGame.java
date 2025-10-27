package racingcar;

public class RacingGame {
    private final Cars cars;
    private Round round;
    private final MovingRule movingRule;

    public RacingGame(Cars cars, MovingRule movingRule, Round round) {
        this.cars = cars;
        this.movingRule = movingRule;
        this.round = round;
    }

    public static RacingGame of(Cars cars, Round round, MovingRule movingRule) {
        return new RacingGame(cars, movingRule, round);
    }

    public boolean playable() {
        return round.hasNextRound();
    }

    public void play() {
        round = round.decrease();
        cars.moveAll(movingRule);
    }
}
