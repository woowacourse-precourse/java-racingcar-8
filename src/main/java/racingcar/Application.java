package racingcar;

import racingcar.controller.RacingCarController;
import racingcar.domain.game.RacingCarGame;
import racingcar.service.RacingCarService;
import racingcar.valid.InputValidatorFacade;
import racingcar.valid.Validator;
import racingcar.valid.input.CarNameDuplicateValidator;
import racingcar.valid.input.CarNameFormatValidator;
import racingcar.valid.input.ConsoleInputIsBlankValidator;
import racingcar.valid.input.ConsoleInputMoveCountValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        var inputView = new InputView();
        var outputView = new OutputView();

        var inputValidatorFacade = getInputValidatorFacade();

        RacingCarGame racingCarGame = new RacingCarGame();

        var racingCarService = new RacingCarService(racingCarGame);

        var racingCarController = new RacingCarController(
                inputView, outputView,
                inputValidatorFacade,
                racingCarService
        );

        racingCarController.run();
    }

    private static InputValidatorFacade getInputValidatorFacade() {
        Validator consoleInputIsBlankValidator = new ConsoleInputIsBlankValidator();
        Validator consoleInputMoveCountValidator = new ConsoleInputMoveCountValidator();
        Validator carNameDuplicateValidator = new CarNameDuplicateValidator();
        Validator carNameFormatValidator = new CarNameFormatValidator();

        return new InputValidatorFacade(
                consoleInputIsBlankValidator, consoleInputMoveCountValidator,
                carNameDuplicateValidator, carNameFormatValidator
        );
    }
}
