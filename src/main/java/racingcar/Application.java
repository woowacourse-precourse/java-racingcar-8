package racingcar;

import racingcar.controller.RacingController;
import racingcar.view.RacingView;

public class Application {
    public static void main(String[] args) {
        RacingView racingView = new RacingView();

        RacingController racingController = RacingController.viewOf(racingView);
        racingController.run();
    }
}
