package racingcar.controller;

import java.util.Arrays;
import java.util.List;
import racingcar.model.Car;
import racingcar.model.RacingGame;
import racingcar.parser.InputParser;
import racingcar.validator.CarNameValidator;
import racingcar.validator.RoundCountValidator;
import racingcar.view.Input;
import racingcar.view.Output;

public class RacingGameController {
    private final Input input;
    private final Output output;
    private final InputParser inputParser;

    public RacingGameController() {
        this.input = new Input();
        this.output = new Output();
        this.inputParser = new InputParser();
    }

    public void run() {
        String[] carNames = readAndValidateCarNames();
        int roundCount = readAndValidateRoundCount();

        Car[] cars = createCars(carNames);
        RacingGame game = new RacingGame(cars, roundCount);

        playGame(game);
        printWinners(game);
    }

    private String[] readAndValidateCarNames() {
        String carNamesInput = input.inputCarName();
        String[] carNames = inputParser.parseCarNames(carNamesInput);
        CarNameValidator.validateAll(carNames);
        return carNames;
    }

    private int readAndValidateRoundCount() {
        String roundCountInput = input.inputRoundCount();
        return RoundCountValidator.validate(roundCountInput);
    }

    private Car[] createCars(String[] carNames) {
        return Arrays.stream(carNames)
                .map(Car::new)
                .toArray(Car[]::new);
    }

    private void playGame(RacingGame game) {
        output.printResultStart();
        for (int i = 0; i < game.getRoundCount(); i++) {
            playRound(game);
        }
    }

    private void playRound(RacingGame game) {
        Arrays.stream(game.getCars()).forEach(Car::move);
        output.printRoundResult(game.getCars());
    }

    private void printWinners(RacingGame game) {
        List<Car> winners = game.getWinners();
        output.printWinners(winners);
    }
}
