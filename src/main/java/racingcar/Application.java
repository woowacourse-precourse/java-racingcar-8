package racingcar;

import racingcar.controller.RacingController;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: static 최소화, view를 controller 내부에서, try-catch-resource 사용
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        RacingController racingController = new RacingController(inputView, outputView);
        racingController.processRacing();
    }
}
