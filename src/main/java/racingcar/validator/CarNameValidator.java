package racingcar.validator;

import java.util.regex.Pattern;
import racingcar.constant.ErrorMessage;

public class CarNameValidator {
    private static final Pattern CAR_NAME_PATTERN = Pattern.compile(
            "^([a-zA-Z0-9가-힣]{1,5})(,[a-zA-Z0-9가-힣]{1,5})*$");

    private boolean isValidCarNames(String input) {
        return CAR_NAME_PATTERN.matcher(input).matches();
    }

    public String validate(String input) {
        if (!isValidCarNames(input)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_FORM.getMessage());
        }
        return input;
    }
}
