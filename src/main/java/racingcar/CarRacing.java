package racingcar;

import racingcar.domain.CarNames;
import racingcar.domain.Cars;
import racingcar.domain.Round;
import racingcar.domain.util.Parser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class CarRacing {
    private final InputView inputView;
    private final OutputView outputView;
    private final Parser parser;

    public CarRacing(InputView inputView, OutputView outputView, Parser parser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.parser = parser;
    }

    public void playRacing() {
        outputView.printInputNameMessage();
        CarNames carNames = parser.parseName(inputView.userInput());
        Cars cars = carNames.createCars();

        outputView.printInputRoundMessage();
        Round round = Round.from(inputView.userInput());

        outputView.printOutputResultMessage();
        while(round.next()) {
            cars.moveAll();
            outputView.printCarsState(cars);
        }

        Cars winners = cars.findWinners();
        outputView.printWinners(winners);
    }
}
