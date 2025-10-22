package racingcar;

public class InputValidator {
    public static void validateCarNamesInput(String userInput) {
        if (userInput.isEmpty() || userInput.isBlank()) {
            String message = "정해진 형식으로 자동차 이름을 입력해주세요. 공백은 불가합니다.";
            throw new IllegalArgumentException(message);
        }
    }
}
