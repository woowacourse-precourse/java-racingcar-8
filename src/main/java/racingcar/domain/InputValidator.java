package racingcar.domain;

public class InputValidator {
    public static void validateCarNamesInput(String userInput) {
        if (userInput.isEmpty()) {
            String message = "정해진 형식으로 자동차 이름을 입력해주세요. 공백은 불가합니다.";
            throw new IllegalArgumentException(message);
        }
    }

    public static void validateRoundsInput(String userInput) {
        if (userInput.isEmpty()) {
            String message = "정해진 형식으로 시도 횟수를 입력해주세요. 공백은 불가합니다.";
            throw new IllegalArgumentException(message);
        }

        if (containsNonDigit(userInput)) {
            String message = "시도 횟수는 숫자(0-9)만 입력해주세요.";
            throw new IllegalArgumentException(message);
        }
    }

    private static boolean containsNonDigit(String userInput) {
        return !userInput.chars()
                .allMatch(ch -> ('0' <= ch) && (ch <= '9'));
    }
}
