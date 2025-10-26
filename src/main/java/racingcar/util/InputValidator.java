package racingcar.util;

import java.util.*;

public class InputValidator {

    public static final int MAX_NAME_LENGTH = 5;
    public static final String ERROR_EMPTY_NAME = "자동차 이름은 공백일 수 없습니다.";
    public static final String ERROR_INVALID_NAME_LENGTH =
            "자동차 이름은 " + MAX_NAME_LENGTH + "글자를 넘을 수 없습니다.";
    public static final String ERROR_DUPLICATES = "자동차 이름은 중복될 수 없습니다.";
    public static final String ERROR_NUMBER_FORMAT = "숫자만 입력 가능합니다.";
    public static final String ERROR_MIN_NUMBER = "시도 횟수는 최소 1회 이상이어야 합니다.";

    private InputValidator() {
    }

    private static void validateDuplicates(List<String> nameCollections) {
        Set<String> duplicationCheck = new HashSet<>();
        //1. Set 자료구조에서 중복이 발생하면 add 가 false 로 반환한다
        for (String name : nameCollections) {
            if (!duplicationCheck.add(name)) {
                throw new IllegalArgumentException(ERROR_DUPLICATES);
            }
        }
    }

    private static void validateLength(List<String> nameCollections) {
        for (String name : nameCollections) {
            if (name.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException(ERROR_INVALID_NAME_LENGTH);
            }
            if (name.isEmpty()) {
                throw new IllegalArgumentException(ERROR_EMPTY_NAME);
            }
        }
    }

    public static void validateCarNames(List<String> nameCollections) {
        validateDuplicates(nameCollections);
        validateLength(nameCollections);
    }

    public static int convertToInt(String input) {
        try {
            int result = Integer.parseInt(input);
            if (result < 1) {
                throw new IllegalArgumentException(ERROR_MIN_NUMBER);
            }
            return result;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NUMBER_FORMAT);
        }
    }
}
