package racingcar.config;

import racingcar.domain.RacingGame;
import racingcar.domain.car.CarFactory;
import racingcar.domain.race.RaceRound;
import racingcar.domain.race.WinnerSelector;
import racingcar.domain.support.MissionUtilsNumberGenerator;
import racingcar.domain.support.NumberGenerator;
import racingcar.external.InputView;
import racingcar.external.ResultView;

public class AppConfig {

    public RacingGame racingGame() {
        return new RacingGame(
                inputView(),
                resultView(),
                carFactory(),
                raceRound(),
                winnerSelector(),
                numberGenerator()
        );
    }

    private InputView inputView() {
        return new InputView();
    }

    private ResultView resultView() {
        return new ResultView();
    }

    private CarFactory carFactory() {
        return new CarFactory();
    }

    private RaceRound raceRound() {
        return new RaceRound();
    }

    private WinnerSelector winnerSelector() {
        return new WinnerSelector();
    }

    private NumberGenerator numberGenerator() {
        return new MissionUtilsNumberGenerator();
    }
}
