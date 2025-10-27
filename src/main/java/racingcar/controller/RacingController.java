package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.Participants;
import racingcar.domain.Race;
import racingcar.domain.strategy.RandomMoveStrategy;
import racingcar.util.CarNameParser;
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
        Race race = generateRace();

        race.start();

        printResult(race);

        printWinners(race);
    }

    private Race generateRace( ) {
        Participants participants = setUpParticipants();
        int maxRound = setUpMaxRound();

        return new Race(participants, maxRound);
    }

    private Participants setUpParticipants() {
        String names = readCarNames();
        List<Car> participants = generateParticipants(names);
        return new Participants(participants);
    }

    private String readCarNames() {
        outputView.printEnterCarNames();
        return inputView.readCarNames();
    }

    private List<Car> generateParticipants(String names) {
        List<String> nameList =  CarNameParser.parseCarNames(names);
        return nameList.stream()
                .map(this::generateRandomlyMoveCar)
                .toList();
    }

    private Car generateRandomlyMoveCar(String name) {
        return new Car(new RandomMoveStrategy(), name);
    }

    private int setUpMaxRound() {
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
