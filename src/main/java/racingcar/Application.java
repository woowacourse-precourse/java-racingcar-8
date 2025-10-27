package racingcar;

import racingcar.service.RacingService;
import racingcar.util.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        InputView inputView = new InputView();
        InputValidator inputValidator = new InputValidator();
        OutputView outputView = new OutputView();
        RacingService racingService = new RacingService();

        Racingcar racingcar = new Racingcar(inputView, inputValidator, outputView, racingService);
        racingcar.run();
    }
}
