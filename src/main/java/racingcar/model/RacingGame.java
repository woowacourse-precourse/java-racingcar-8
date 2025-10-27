package racingcar.model;

import java.util.List;
import racingcar.model.strategy.MovingRule;
import racingcar.model.vo.Position;
import racingcar.model.vo.Round;

public class RacingGame {
    private final Cars cars;
    private Round round;
    private final MovingRule movingRule;

    public RacingGame(final Cars cars, final MovingRule movingRule, final Round round) {
        this.cars = cars;
        this.movingRule = movingRule;
        this.round = round;
    }

    public static RacingGame of(final Cars cars, final Round round, final MovingRule movingRule) {
        return new RacingGame(cars, movingRule, round);
    }

    public boolean playable() {
        return round.hasNextRound();
    }

    public void play() {
        round = round.decrease();
        cars.moveAll(movingRule);
    }

    public List<Car> getRoundResult() {
        return cars.getCars()
                .stream()
                .toList();
    }

    public List<Car> getWinners() {
        final Position maxPosition = cars.getMaxPosition();
        return cars.findAllByPosition(maxPosition);
    }
}
