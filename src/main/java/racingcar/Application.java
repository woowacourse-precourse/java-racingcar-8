package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {

        RacingGameController racingGameController = new RacingGameController();

        try {
            racingGameController.run();
        } catch (IllegalArgumentException e) {
            OutputView.printErrorMessage(e.getMessage());
        }

    }
}
