package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.view.input.ConsoleInputView;
import racingcar.view.output.ConsoleOutputView;

public class RacingController {

    private final ConsoleInputView inputView;
    private final ConsoleOutputView outputView;

    public RacingController(ConsoleInputView inputView, ConsoleOutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String names = readCarNames();

        Cars participants = generateParticipants(names);

        startRace(participants);

        Cars winner = determineWinner(participants);

        printWinner(winner);
    }

    private Cars generateParticipants(String names) {
        return null;
    }

    private String readCarNames() {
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
