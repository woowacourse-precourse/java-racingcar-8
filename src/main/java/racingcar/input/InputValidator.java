package racingcar.input;

import racingcar.constant.ErrorMessage;
import racingcar.util.StringUtils;

public class InputValidator {

    private InputValidator() {}

    public static void validate(String input) {
        if (StringUtils.isBlank(input)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
    }
}
