package racingcar;

import java.util.List;
import racingcar.controller.InputParser;
import racingcar.controller.InputValidator;
import racingcar.model.Car;
import racingcar.model.NumberGenerator;
import racingcar.model.RacingGame;
import racingcar.model.RandomGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        try {
            String carNamesInput = InputView.readCarNames();
            String roundCountInput = InputView.readRoundCount();

            List<String> carNames = InputParser.parseCarNames(carNamesInput);
            int roundCount = InputValidator.validateRoundCount(roundCountInput);

            List<Car> carList = carNames.stream().map(Car::new).toList();
            NumberGenerator generator = new RandomGenerator();

            RacingGame racingGame = new RacingGame(carList, generator);

            OutputView.printRaceStart();
            for (int i = 0; i < roundCount; i++) {
                racingGame.playOneRound();
                OutputView.printRoundResult(racingGame.getCars());
            }

            List<Car> winners = racingGame.getWinners();
            OutputView.printWinners(winners);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
