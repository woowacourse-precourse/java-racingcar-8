package racingcar.config;

import java.util.List;
import racingcar.model.RacingCars;
import racingcar.model.RacingGame;
import racingcar.model.RacingRound;
import racingcar.model.generator.RandomValueGenerator;
import racingcar.model.generator.ValueGenerator;
import racingcar.model.predicate.MovePredicateFactory;
import racingcar.model.predicate.ThresholdMovePredicateFactory;

public class RacingGameConfig {

    private static final long THRESHOLD = 4;
    private static final int MIN_RANGE = 0;
    private static final int MAX_RANGE = 9;

    public static RacingGame createRacingGame(long round, List<String> names) {
        MovePredicateFactory movePredicateFactory = createMovePredicateFactory();
        return new RacingGame(new RacingRound(round), RacingCars.from(names), movePredicateFactory);
    }

    private static MovePredicateFactory createMovePredicateFactory() {
        return new ThresholdMovePredicateFactory(THRESHOLD, createRandomValueGenerator());
    }

    private static ValueGenerator createRandomValueGenerator() {
        return new RandomValueGenerator(MIN_RANGE, MAX_RANGE);
    }
}
