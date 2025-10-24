package racingcar;

import racingcar.controller.RacingController;
import racingcar.model.RacingRequest;
import racingcar.model.RacingResponse;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: static 최소화, view를 controller 내부에서, try-catch-resource 사용
        String carNames = InputView.carNames();
        String totalTurn = InputView.totalTurn();
        RacingRequest request =  new RacingRequest(totalTurn, carNames);

        RacingController racingController = RacingController.requestOf(request);
        RacingResponse response = racingController.processRacing();

        OutputView.result(response);
    }
}
