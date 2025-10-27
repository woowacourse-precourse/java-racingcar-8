package racingcar.config;

import racingcar.controller.RacingGameController;
import racingcar.domain.car.CarName;
import racingcar.domain.car.parser.CarNameParser;
import racingcar.domain.car.parser.Parser;
import racingcar.domain.race.judge.DistanceBasedWinnerJudge;
import racingcar.domain.race.judge.WinnerJudge;
import racingcar.domain.race.strategy.MoveStrategy;
import racingcar.domain.race.strategy.ThresholdMoveStrategy;
import racingcar.provider.NumberProvider;
import racingcar.provider.RandomNumberProvider;

public class DIFactory {
    
    public static RacingGameController createRacingGameController() {
        return new RacingGameController(
            createWinnerJudge(),
            createNumberProvider(),
            createMoveStrategy(),
            createCarNameParser()
        );
    }
    
    private static WinnerJudge createWinnerJudge() {
        return new DistanceBasedWinnerJudge();
    }
    
    private static NumberProvider createNumberProvider() {
        return new RandomNumberProvider();
    }
    
    private static MoveStrategy<Integer> createMoveStrategy() {
        return new ThresholdMoveStrategy();
    }
    
    private static Parser<CarName> createCarNameParser() {
        return new CarNameParser();
    }
}