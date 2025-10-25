package racingcar.input;

import org.junit.platform.commons.util.StringUtils;
import racingcar.constant.ErrorMessage;

public class InputValidator {

    private InputValidator() {}

    public static void validate(String input) {
        if (StringUtils.isBlank(input)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
    }
}
