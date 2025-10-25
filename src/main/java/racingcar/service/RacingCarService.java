package racingcar.service;

import java.util.List;
import racingcar.common.parser.InputParser;
import racingcar.controller.command.Input;
import racingcar.domain.Cars;
import racingcar.domain.RacingGame;

public class RacingCarService {

    private final RacingGame racingGame;

    public RacingCarService(RacingGame racingGame) {
        this.racingGame = racingGame;
    }

    public Cars createCars(Input input) {
        List<String> carNames = InputParser.split(input.getCarName());
        return new Cars(carNames);
    }

    public void createRacingGame(Cars cars, int tryRound) {
        racingGame.play(cars, tryRound);
    }
}
