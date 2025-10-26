package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.util.CarNameParser;
import racingcar.domain.Cars;
import racingcar.domain.Race;
import racingcar.domain.strategy.RandomMoveStrategy;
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
        Race race = setUpRace();

        race.start();

        printResult(race);

        printWinner(race);
    }

    private Race setUpRace( ) {
        Cars participants = setUpParticipants();
        int maxRound = readMaxRound();

        return new Race(participants, maxRound);
    }

    private Cars setUpParticipants() {
        String names = readCarNames();
        List<String> nameList = parseParticipantNames(names);
        return generateParticipants(nameList);
    }

    private String readCarNames() {
        outputView.printEnterCarNames();
        return inputView.readCarNames();
    }

    private List<String> parseParticipantNames(String names) {
        return CarNameParser.parseCarNames(names);
    }

    private Cars generateParticipants(List<String> names) {
        List<Car> participants = names.stream()
                .map(this::generateRandomlyMoveCar)
                .toList();
        return new Cars(participants);
    }

    private Car generateRandomlyMoveCar(String name) {
        return new Car(new RandomMoveStrategy(), name);
    }

    private int readMaxRound() {
        outputView.printEnterMaxRound();
        return inputView.readMaxRound();
    }

    private void printResult(Race race) {
        outputView.printRoundResult(race.getRecorder());
    }

    private void printWinner(Race race) {
        outputView.printWinner(race.winner());
    }
}
