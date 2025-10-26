package racingcar.util;

import java.util.regex.Pattern;

public class Validator {

    private static final String INPUT_PATTERN = "^[^,]+(,[^,]+)*$";


    public static void validateInputPattern(String input) {

        if (!Pattern.matches(INPUT_PATTERN, input)) {
            throw new IllegalArgumentException("입력 형식이 맞지 않습니다.");
        }
    }

    public static void validateInputLength(String name) {

        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }


}

