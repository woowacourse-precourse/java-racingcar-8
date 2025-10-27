package racingcar.handler;

import racingcar.validator.InputValidator;
import racingcar.view.InputView;

import java.util.Arrays;
import java.util.List;

public class InputHandler {
    private final InputView inputView = new InputView();

    public List<String> getCarNames() {
        String input = inputView.inputCarName();
        InputValidator.validateInput(input);
        return Arrays.asList(input.split(","));
    }

    public int getTryCount() {
        String input = inputView.inputTryCount();
        InputValidator.validateTryCount(input);
        return Integer.parseInt(input);
    }
}
