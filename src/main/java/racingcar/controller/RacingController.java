package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.util.CarNameParser;
import racingcar.domain.Participants;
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

        printWinners(race);
    }

    private Race setUpRace( ) {
        Participants participants = setUpParticipants();
        int maxRound = readMaxRound();

        return new Race(participants, maxRound);
    }

    private Participants setUpParticipants() {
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

    private Participants generateParticipants(List<String> names) {
        List<Car> participants = names.stream()
                .map(this::generateRandomlyMoveCar)
                .toList();
        return new Participants(participants);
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

    private void printWinners(Race race) {
        outputView.printWinner(race.winners());
    }
}
