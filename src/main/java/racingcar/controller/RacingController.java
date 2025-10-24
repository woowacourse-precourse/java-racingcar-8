package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.CarNameDelimiter;
import racingcar.domain.Cars;
import racingcar.domain.Race;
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

        List<String> nameList = parseParticipantNames(names);
        Cars participants = generateParticipants(nameList);

        int round = readRaceRound();

        Race race = new Race(participants, round);
        startRace(race);

        Cars winner = determineWinner(participants);

        printWinner(winner);
    }

    private String readCarNames() {
        outputView.printEnterCarNames(carNameDelimiter);
        return inputView.readCarNames();
    }

    private List<String> parseParticipantNames(String names) {
        return carNameDelimiter.parseName(names);
    }

    private Cars generateParticipants(List<String> names) {
        List<Car> participants = names.stream()
                .map(Car::new)
                .toList();
        return new Cars(participants);
    }

    private int readRaceRound() {
        outputView.printEnterRaceRound();
        return inputView.readRaceRound();
    }

    private void startRace(Race race) {
        outputView.printExecutionResult();
        race.start();
    }

    private Cars determineWinner(Cars participants) {
        return null;
    }

    private void printWinner(Cars winner) {
    }
}
