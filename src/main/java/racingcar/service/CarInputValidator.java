package racingcar.service;

import java.util.List;

public class CarInputValidator {

    public static List<String> carInputValidator(String input) {
        input = input.trim(); // 입력값 앞뒤 공백 제거(사용자 실수 방지)
        commaCheck(input);
        endCheck(input);
        String[] names = input.split(",");
        stringBlankCheck(names);
        nameBlankCheck(names);
        return List.of(names);
    }

    private static void nameBlankCheck(String[] input) {
        for (String name : input) {
            validateNameBlank(name);
        }
    }

    private static void validateNameBlank(String name) {
        if (name.contains(" ")) {
            throw new IllegalArgumentException("이름에는 공백이 포함될 수 없습니다.");
        }
    }

    private static void stringBlankCheck(String[] input) {
        for (String name : input) {
            validateStringBlank(name);
        }
    }

    private static void validateStringBlank(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("빈 문자열이 포함되어 있습니다.");
        }
    }

    private static void commaCheck(String input) {
        String regex = "^[a-zA-Z0-9, ]+$";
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
