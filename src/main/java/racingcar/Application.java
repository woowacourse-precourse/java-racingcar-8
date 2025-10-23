package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        InputNamesSplitter inputNamesSplitter = new InputNamesSplitter();

        List<String> carNames = inputNamesSplitter.getSplitNames(InputView.inputCarNames());
        CarRacingManager carRacingManager = new CarRacingManager(carNames);

        int rounds = InputView.inputTryingCount();

        OutputView.printResultMessage();
        for (int i = 0; i < rounds; i++) {
            carRacingManager.playRound();
            System.out.println();
        }
        OutputView.printWinner(carRacingManager.getWinners());
    }
}
