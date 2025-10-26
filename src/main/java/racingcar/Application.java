package racingcar;

import racingcar.controller.RacingController;
import racingcar.service.RacingService;
import racingcar.view.ExceptionView;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        ExceptionView exceptionView = new ExceptionView();
        RacingService racingService = new RacingService();
        RacingController controller = new RacingController(inputView, outputView, racingService);

        try {
            controller.run();
        } catch (IllegalArgumentException e) {
            exceptionView.printExceptionOutput(e.getMessage());
            throw e;
        }
    }
}
