package racingcar;

import racingcar.service.RacingService;
import racingcar.util.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Racingcar {
    InputView inputView;
    InputValidator inputValidator;
    OutputView outputView;
    RacingService racingService;

    Racingcar(InputView inputView, InputValidator inputValidator, OutputView outputView, RacingService racingService) {
        this.inputView = inputView;
        this.inputValidator = inputValidator;
        this.outputView = outputView;
        this.racingService = racingService;
    }

    public void run() {
        List<String> carNames = inputView.getCarNames();
        inputValidator.ValidateCarName(carNames);
        int count = inputView.getAttemptCount();
        inputValidator.ValidateAttemptCount(count);
        int[] status = new int[carNames.size()];

        playRacing(count, status, carNames);
        List<String> winners = racingService.findWinners(carNames, status);

        outputView.printWinner(winners);
    }

    private void playRacing(int count, int[] status, List<String> carNames) {
        for (int i = 0; i < count; i++) {
            racingService.playRound(status);
            outputView.printStatus(carNames, status);
        }
    }
}
