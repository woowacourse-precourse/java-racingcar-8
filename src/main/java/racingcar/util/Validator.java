package racingcar.util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Validator {

    // --- 상수 정의 ---
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_TRY_COUNT = 1;
    private static final String DELIMITER = ",";
    private static final String ERROR_PREFIX = "[ERROR] ";


    // --- 자동차 이름 유효성 검사 ---

    /**
     * 입력 받은 자동차 이름을 유효성 검사를 거친 후 배열로 변환
     * @param input 경주할 자동차 이름들 (쉼표로 구분)
     * @return 자동차 이름 배열
     */
    public static List<String> validateCarNames(String input) {
        List<String> names = Arrays.stream(input.split(DELIMITER, -1))
                .map(String::trim)
                .collect(Collectors.toList());

        for (String name : names) {
            validateNameLength(name); // 길이 검사
            validateNameIsNotBlank(name); // 공백 검사
        }

        validateDuplicates(names); // 중복 검사

        return names;
    }

    /**
     * 단일 자동차 이름이 5자를 초과하는지 검사
     */
    public static void validateNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(ERROR_PREFIX + "자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    /**
     * 자동차 이름이 중복되는지 검사
     */
    public static void validateDuplicates(List<String> names) {
        // 중복을 허용하지 않는 Set 배열로 바꿔서 size()로 중복 검사
        Set<String> uniqueNames = new HashSet<>(names);

        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException(ERROR_PREFIX + "자동차 이름은 중복될 수 없습니다.");
        }
    }

    /**
     * 자동차 이름에 공백이 들어가는지 검사
     */
    public static void validateNameIsNotBlank (String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(ERROR_PREFIX + "자동차 이름은 공백이 될 수 없습니다.");
        }
    }


    // --- 시도 횟수 유효성 검사 ---

    /**
     * 시도 횟수 입력을 검증하고, int로 반환
     * @param input 사용자가 입력한 시도 횟수
     * @return 유효성 검증된 시도 횟수
     */
    public static int validateTryCount(String input) {
        int tryCount = parseNumeric(input); // 숫자인지 검사

        validateTryCountRange(tryCount); // 유효한 숫자인지 검사

        return tryCount;
    }

    /**
     * 입력 문자열을 int로 변환
     */
    private static int parseNumeric(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + "시도 횟수는 숫자여야 합니다.");
        }
    }

    /**
     * 시도 횟수가 1 미만인지 검사.
     */
    private static void validateTryCountRange(int tryCount) {
        if (tryCount < MIN_TRY_COUNT) {
            throw new IllegalArgumentException(ERROR_PREFIX + "시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
