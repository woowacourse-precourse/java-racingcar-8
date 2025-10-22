package racingcar;

import java.util.List;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingCarGameRunner {

    RacingCarFactory racingCarFactory = new RacingCarFactory();

    public void run(){
        String input = InputView.inputCarName();
        Integer trialCount = InputView.getTrialCount();
        String[] carNames = extractCarNames(input);
        List<Car> cars = racingCarFactory.initializeCars(carNames);
        RacingCarGame racingCarGame = new RacingCarGame(cars);
        racingCarGame.executeRace(trialCount);

        List<String> winners = racingCarGame.findWinners();
        OutputView.printWinningCars(winners);
    }

    public String[] extractCarNames(String carString) {
        return carString.split(",");
    }
}
