package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.CarNameDelimiter;
import racingcar.domain.Cars;
import racingcar.domain.strategy.RandomMoveStrategy;
import racingcar.exception.ErrorCode;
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

        int maxRound = readMaxRound();
        validateMaxRound(maxRound);

        startRace(participants, maxRound);

        Cars winner = determineWinner(participants);

        printWinner(winner);
    }

    private String readCarNames() {
        outputView.printEnterCarNames(carNameDelimiter);
        return inputView.readCarNames();
    }

    private List<String> parseParticipantNames(String names) {
        return carNameDelimiter.parseCarNames(names);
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

    private void validateMaxRound(int maxRound) {
        if (maxRound < 1) {
            throw new IllegalArgumentException(ErrorCode.INVALID_MAX_ROUND.message());
        }
    }

    private void startRace(Cars participants, int maxRound) {
        outputView.printExecutionResult();
        for (int round = 0; round < maxRound; round++) {
            participants.tryToMoveForEach();
            outputView.printRoundResult(participants);
        }
    }

    private Cars determineWinner(Cars participants) {
        return participants.frontRunner();
    }

    private void printWinner(Cars winner) {
        outputView.printWinner(winner);
    }
}
