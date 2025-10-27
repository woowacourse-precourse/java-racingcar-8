package racingcar;

import racingcar.Controller.RacingController;
import racingcar.View.InputView;

public class Application {
    public static void main(String[] args) {

        InputView inputView = new InputView();

        RacingController racingController = new RacingController(inputView);
        racingController.getInfo();
        racingController.startRace();

    }
}
