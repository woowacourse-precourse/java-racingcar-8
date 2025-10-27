package racingcar.util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Validator {

    private static final int MAX_NAME_LENGTH = 5;
    private static final String COMMA = ",";

    // 자동차 이름 *그룹* 입력에 대한 검증
    public static void validateCarNamesInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }
        if (input.endsWith(COMMA)) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,)로 끝날 수 없습니다.");
        }

        String[] names = input.split(COMMA);
        validateNoEmptyNames(names);
        validateNoDuplicateNames(names);
    }

    // 개별 자동차 이름 길이에 대한 검증 (Car 생성자에서 호출)
    public static void validateCarNameLength(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("이름은 공백일 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    // 시도 횟수 입력에 대한 검증
    public static void validateAttemptCount(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("시도 횟수가 입력되지 않았습니다.");
        }

        int count;
        try {
            count = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    // (Helper) 빈 이름이 있는지 검증 (e.g., "pobi,,woni")
    private static void validateNoEmptyNames(String[] names) {
        if (Arrays.stream(names).anyMatch(String::isBlank)) {
            throw new IllegalArgumentException("자동차 이름은 공백이거나 비어있을 수 없습니다.");
        }
    }

    // (Helper) 중복된 이름이 있는지 검증
    private static void validateNoDuplicateNames(String[] names) {
        Set<String> uniqueNames = new HashSet<>(Arrays.asList(names));
        if (uniqueNames.size() != names.length) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }
}