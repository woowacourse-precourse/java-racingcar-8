package racingcar;

import racingcar.controller.RacingCarGameController;
import racingcar.service.ConsoleRacingCarGameService;
import racingcar.service.RacingCarGameService;
import racingcar.view.input.CarsConsoleInputView;
import racingcar.view.input.CarsInputView;
import racingcar.view.input.RoundConsoleInputView;
import racingcar.view.input.RoundInputView;
import racingcar.view.ouput.ConsoleOutputView;
import racingcar.view.ouput.OutputView;

public class Application {
    public static void main(String[] args) {
        CarsInputView carsInputView = new CarsConsoleInputView();
        RoundInputView roundInputView = new RoundConsoleInputView();
        OutputView outputView = new ConsoleOutputView();
        RacingCarGameService service = new ConsoleRacingCarGameService();

        RacingCarGameController controller = new RacingCarGameController(
                carsInputView,
                roundInputView,
                outputView,
                service
        );
        controller.run();
    }
}
