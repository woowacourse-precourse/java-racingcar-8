package racingcar.util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 사용자 입력값에 대한 유효성 검사를 담당하는 유틸리티 클래스입니다.
 */
public class Validator {

    private static final String TRY_COUNT_NOT_A_NUMBER_MSG = "[ERROR] 시도 횟수는 숫자여야 합니다.";
    private static final String TRY_COUNT_NOT_POSITIVE_MSG = "[ERROR] 시도 횟수는 1 이상의 양의 정수여야 합니다.";
    private static final String NAMES_DUPLICATED_MSG = "[ERROR] 자동차 이름은 중복될 수 없습니다.";
    private static final String NAME_DELIMITER = ",";

    /**
     * 시도 횟수 입력(String)이 유효한 양의 정수인지 검증합니다.
     */
    public static int validateTryCount(String input) {
        int tryCount;
        try {
            tryCount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(TRY_COUNT_NOT_A_NUMBER_MSG);
        }

        if (tryCount < 1) {
            throw new IllegalArgumentException(TRY_COUNT_NOT_POSITIVE_MSG);
        }
        return tryCount;
    }

    /**
     * 자동차 이름 입력(String)을 쉼표로 분리하고 중복을 검증합니다.
     * (이름 자체의 유효성 검사(길이 등)는 Car 생성자가 담당합니다)
     */
    public static List<String> validateCarNames(String input) {
        // "pobi," 처럼 마지막이 비어있는 경우도 포함시키기 위해 -1 옵션 사용
        List<String> names = Arrays.stream(input.split(NAME_DELIMITER, -1))
                .map(String::trim) // Car 생성자에서도 trim을 하지만, 중복 검사를 위해 여기서도 trim
                .toList();

        validateDuplicates(names);

        return names;
    }

    private static void validateDuplicates(List<String> names) {
        Set<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException(NAMES_DUPLICATED_MSG);
        }
    }
}