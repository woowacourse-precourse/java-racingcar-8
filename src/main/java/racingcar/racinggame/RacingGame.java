package racingcar.racinggame;

import racingcar.racinggame.predicate.MovePredicate;
import racingcar.racinggame.predicate.MovePredicateFactory;

public class RacingGame {

    private final RacingRound racingRound;
    private final RacingCars cars;
    private final MovePredicateFactory movePredicateFactory;
    private final GameResult gameResult;

    public RacingGame(RacingRound racingRound, RacingCars cars, MovePredicateFactory movePredicateFactory) {
        this.racingRound = racingRound;
        this.cars = cars;
        this.movePredicateFactory = movePredicateFactory;
        this.gameResult = new GameResult();
    }

    public GameResult play() {
        while (racingRound.tryNextRound()) {
            MovePredicate predicate = movePredicateFactory.createPredicate();
            cars.moveAll(predicate);
            this.gameResult.addSnapShot(cars.toSnapShot());
        }

        return this.gameResult;
    }
}
