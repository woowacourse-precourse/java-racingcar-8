package racingcar.Controller;

import java.util.ArrayList;
import java.util.List;
import racingcar.Model.Cars;
import racingcar.Model.RandomNumberGenerator;
import racingcar.Utils.InputParser;
import racingcar.Utils.InputValidator;
import racingcar.View.ConsoleView;

public class RacingCarController {
    private final InputParser parser;
    private final InputValidator validator;
    private final RandomNumberGenerator randomNumberGenerator;
    private final ConsoleView view;

    public RacingCarController(
            InputParser parser,
            InputValidator validator,
            RandomNumberGenerator randomNumberGenerator,
            ConsoleView view) {
        this.parser = parser;
        this.validator = validator;
        this.randomNumberGenerator = randomNumberGenerator;
        this.view = view;
    }

    public void run() {
        List<String> carNames = getCarNames();
        Integer stepCount = getStepCount();

        Cars cars = createCars(carNames);

        playRacingGame(cars, stepCount);
    }

    private List<String> getCarNames() {
        String carNamesInput = view.printAndGetInput(
                "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        validator.validateCarNames(carNamesInput);
        return parser.parseCarNames(carNamesInput);
    }

    private Integer getStepCount() {
        String tryCountInput = view.printAndGetInput(
                "시도할 횟수는 몇회인가요?");
        validator.validateStepCount(tryCountInput);
        return parser.parseStepCount(tryCountInput);
    }

    private Cars createCars(List<String> carNames) {
        return new Cars(carNames);
    }

    private void playRacingGame(Cars cars, Integer stepCount) {
        for (int step = 0; step < stepCount; step++) {
            List<Integer> randomNumbers = randomNumberGenerator.generateMultiple(
                    cars.getAllPositions().size());
            cars.tryMoveAll(randomNumbers);
            view.output.printStepResult(cars.getAllStates());
        }

        List<String> winnerNames = cars.getWinners();
        view.output.printGameResult(winnerNames);
    }
}
