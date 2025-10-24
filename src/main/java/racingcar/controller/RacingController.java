package racingcar.controller;

import racingcar.domain.CarNameDelimiter;
import racingcar.domain.Cars;
import racingcar.view.input.ConsoleInputView;
import racingcar.view.output.ConsoleOutputView;

public class RacingController {

    private final ConsoleInputView inputView;
    private final ConsoleOutputView outputView;
    private final CarNameDelimiter carNameDelimiter;

    public RacingController(ConsoleInputView inputView,
                            ConsoleOutputView outputView,
                            CarNameDelimiter carNameDelimiter
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.carNameDelimiter = carNameDelimiter;
    }

    public void run() {
        String names = readCarNames();

        Cars participants = generateParticipants(names);

        startRace(participants);

        Cars winner = determineWinner(participants);

        printWinner(winner);
    }

    private String readCarNames() {
        outputView.printEnterCarNames(carNameDelimiter);
        return inputView.readCarNames();
    }

    private Cars generateParticipants(String names) {
        return null;
    }

    private void startRace(Cars participants) {
    }

    private Cars determineWinner(Cars participants) {
        return null;
    }

    private void printWinner(Cars winner) {
    }
}
