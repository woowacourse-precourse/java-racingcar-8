package racingcar.controller;

import racingcar.Constant;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.utility.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class RacingGameController {

    public void run() {
        String carNamesInput = InputView.inputCarNames();
        String totalRoundsInput = InputView.inputTotalRounds();

        InputValidator.validateCarNames(carNamesInput);
        InputValidator.validateTotalRounds(totalRoundsInput);

        Cars cars = createCars(carNamesInput);
        int totalRounds = Integer.parseInt(totalRoundsInput);
        RacingGame game = new RacingGame(cars, totalRounds);

        OutputView.printResultMessage();
        startRace(game);

        List<Car> winners = game.getWinners();
        OutputView.printWinners(winners);
    }

    private Cars createCars(String carNames) {
        String[] carNamesArray = carNames.split(Constant.NAME_DELIMITER);
        List<Car> cars = new ArrayList<>();
        for (String carName : carNamesArray) {
            String trimmedCarName = carName.trim();
            Car car = new Car(trimmedCarName);
            cars.add(car);
        }
        return new Cars(cars);
    }

    private void startRace(RacingGame game) {
        while (!game.isGameFinished()) {
            game.playRound();
            List<Car> CurrentCars = game.getCurrentCars();
            OutputView.printRoundResult(CurrentCars);
        }
    }
}
