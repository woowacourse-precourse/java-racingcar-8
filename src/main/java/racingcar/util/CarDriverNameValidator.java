package racingcar.domain;

import java.util.Arrays;

public final class CarDriverNameValidator {

    private static final int MAX_NAME_LENGTH = 5;
    private static final String DELIMITER = ",";

    private CarDriverNameValidator() {}

    public static String[] validateCarNames(String input) {
        validateInputNotEmpty(input);
        String[] names = splitNames(input);
        validateNameList(names);
        return names;
    }

    private static void validateInputNotEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }
    }

    private static String[] splitNames(String input) {
        return input.split(DELIMITER);
    }

    private static void validateNameList(String[] names) {
        validateNamesNotEmpty(names);
        validateEachName(names);
    }

    private static void validateNamesNotEmpty(String[] names) {
        if (names.length == 0) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }
    }

    private static void validateEachName(String[] names) {
        Arrays.stream(names).forEach(CarDriverNameValidator::validateSingleCarName);
    }

    private static void validateSingleCarName(String name) {
        if (name == null || name.isBlank() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 " + MAX_NAME_LENGTH + "자 이하만 가능합니다.");
        }
    }
}