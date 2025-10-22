package racingcar.valid.input;

public class ConsoleInputIsBlankValidator {

    public void valid(String consoleInput) {
        if (consoleInput.isBlank()){
            throw new IllegalArgumentException("입력 문자열이 비어있습니다");
        }
    }
}
