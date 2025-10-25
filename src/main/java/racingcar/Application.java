package racingcar;

import racingcar.controller.RacingController;
import racingcar.view.RacingView;

public class Application {
    public static void main(String[] args) {
        // TODO: static 최소화, view를 controller 내부에서, try-catch-resource 사용
        RacingView view = new RacingView();

        RacingController racingController = RacingController.viewOf(view);
        racingController.run();
    }
}
