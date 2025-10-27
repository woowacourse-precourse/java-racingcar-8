package racingcar.application;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.util.NameParser;
import racingcar.util.RoundsParser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGame {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingGame(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        List<String> names = NameParser.parseAndValidate(inputView.readCarName());
        int rounds = RoundsParser.parseAndValidate(inputView.readRounds());

        Cars cars = Cars.from(names);

        outputView.printExecutionHeader();

        for(int i=0; i<rounds; i++) {
            cars.moveAll();
            outputView.printRound(cars.snapshots());
        }

        outputView.printWinners(cars.winnersJoined());
    }
}
