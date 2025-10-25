package racingcar;

import racingcar.controller.RacingController;
import racingcar.model.RacingRequest;
import racingcar.model.RacingResponse;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        RacingRequest request = InputView.getRacingRequest();

        RacingController racingController = RacingController.requestOf(request);
        RacingResponse response = racingController.run();

        OutputView.result(response);
    }
}
