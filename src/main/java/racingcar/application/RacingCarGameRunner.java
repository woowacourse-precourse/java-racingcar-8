package racingcar.application;

import java.util.List;
import racingcar.car.Car;
import racingcar.game.RacingCarGame;
import racingcar.service.CarNameParser;
import racingcar.service.RacingCarFactory;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingCarGameRunner {

    RacingCarFactory racingCarFactory = new RacingCarFactory();
    CarNameParser parser = new CarNameParser();

    public void run() {
        String input = InputView.readCarNames();
        String[] carNames = parser.parse(input);
        Integer trialCount = InputView.getTrialCount();
        List<Car> cars = racingCarFactory.initializeCars(carNames);
        RacingCarGame racingCarGame = new RacingCarGame(cars);
        OutputView.printRacingStartMessage();
        racingCarGame.executeRace(trialCount);

        List<String> winners = racingCarGame.findWinners();
        OutputView.printWinningCars(winners);
    }
}
