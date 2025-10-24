package racingcar.valid.input;

import racingcar.valid.Validator;

public class ConsoleInputIsBlankValidator implements Validator {

    @Override
    public void valid(String consoleInput) {
        isBlank(consoleInput);
    }

    private void isBlank(String consoleInput) {
        if (consoleInput.isBlank()) {
            throw new IllegalArgumentException("입력 문자열이 비어있습니다");
        }
    }
}
