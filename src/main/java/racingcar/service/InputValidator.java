package racingcar.service;

public class InputValidator {

    public void carInputValidator(String input) {
        commaCheck(input);
        endCheck(input);
    }

    private static void commaCheck(String input) {
        String regex = "^[a-zA-Z0-9,]+$";
        if (!input.matches(regex)) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,)로 구분되어야 합니다.");
        }
    }

    private static void endCheck(String input) {
        if (input.endsWith(",")) {
            throw new IllegalArgumentException("마지막 문자는 구분자일 수 없습니다.");
        }
    }
}
