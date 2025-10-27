package racingcar.application;

import java.util.List;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingGame;
import racingcar.io.InputView;
import racingcar.io.OutputView;

public class RacingCarController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingCarController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        outputView.printInputCarNames();
        String carNames = inputView.readInputCarNames();
        RacingGame racingGame = new RacingGame(carNames);

        outputView.printInputAttemptCount();
        String attemptCountInput = inputView.readInputAttemptCount();
        int attemptCount = validateAndParseAttemptCount(attemptCountInput);

        outputView.printRacingStart();
        for (int i = 0; i < attemptCount; i++) {
            List<RacingCar> result = racingGame.start();
            outputView.printRacingGame(result);
        }

        List<String> winners = racingGame.getWinners();
        outputView.printRacingResult(winners);
    }

    private int validateAndParseAttemptCount(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count < 0) {
                throw new IllegalArgumentException("시도 횟수는 0 이상이어야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}