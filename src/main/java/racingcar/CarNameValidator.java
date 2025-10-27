package racingcar;

import java.util.regex.PatternSyntaxException;

public class CarNameValidator {
    private CarNameValidator() {
    }

    public static String[] validateInput(String input) {
        hasBlank(input);
        String[] inputs = hasOtherDelimiter(input);
        checkRepeatedComma(inputs);
        return inputs;
    }

    private static void hasBlank(String input) {
        if (input.contains(" ")) {
            throw new IllegalArgumentException("Invalid Input");
        }
    }

    // 정규식과 일치하지 않음 예외처리
    private static String[] hasOtherDelimiter(String input) {
        try {
            // limit 값 -1 설정: 마지막 빈값("")도 함께 출력
            // 부분 문자열과 delimiter 를 함께 반환
            return input.splitWithDelimiters(",", -1);
        }
        catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("Invalid Input");
        }
    }

    // 중복 "," 에외처리
    private static void checkRepeatedComma(String[] inputs) {
        for (String string : inputs) {
            if (string.isEmpty()) {
                throw new IllegalArgumentException("Delimiter Duplicated: ,");
            }
        }
    }
}
