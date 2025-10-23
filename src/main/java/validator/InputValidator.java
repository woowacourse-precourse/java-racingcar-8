package validator;

import java.util.regex.Pattern;

public class InputValidator {

    public static void validateUserInput(String userInput) {
        String regex = "^[A-Za-z]+(?:,[A-Za-z]+)*$";
        if (!Pattern.matches(regex,userInput)) {
            throw new IllegalArgumentException("사용자의 입력값이 올바르지 않습니다.");
        }
    }
}
