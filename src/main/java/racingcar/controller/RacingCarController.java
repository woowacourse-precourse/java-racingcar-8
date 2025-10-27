package racingcar.controller;

import racingcar.domain.Racing;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingCarController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingCarController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        try {
            Racing racing = inputView.inputCars();
            int count = inputView.inputTryCount();

            outputView.printResultTitle();
            playRace(racing, count);
            outputView.printWinner(racing.findWinner());
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            throw e;
        }
    }

    private void playRace(Racing racing, int count) {
        for (int i = 0; i < count; i++) {
            racing.moveAll();
            outputView.printRacing(racing);
        }
    }
}
