package racingcar.support;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class ValidationUtils {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MINIMUM_CAR_COUNT = 2;

    private ValidationUtils() {}

    /**
     * 사용자 입력의 자동차 이름 목록을 파싱하고 검증한다.
     *
     * 요구 조건:
     * - 쉼표(,)로 구분
     * - 최소 2대 이상 존재
     * - 각 이름은 길이 1~5자 (공백 포함 길이 기준)
     * - 공백만으로 이루어진 이름 금지
     * - 빈 이름 금지
     * - 중복 금지
     *
     * 유효하지 않으면 IllegalArgumentException 발생
     */
    public static List<String> parseAndValidateNames(String rawInput) {
        String[] tokens = rawInput.split(",");

        checkMinimumCarCount(tokens);
        checkEachNameValid(tokens);
        checkNoDuplicate(tokens);

        return copyToList(tokens);
    }

    private static void checkMinimumCarCount(String[] tokens) {
        if (tokens.length < MINIMUM_CAR_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_MINIMUM_COUNT);
        }
    }

    private static void checkEachNameValid(String[] tokens) {
        for (String name : tokens) {
            validateSingleName(name);
        }
    }

    private static void checkNoDuplicate(String[] tokens) {
        Set<String> seen = new HashSet<>();
        for (String name : tokens) {
            if (seen.contains(name)) {
                throw new IllegalArgumentException(ErrorMessage.CAR_NAME_DUPLICATED);
            }
            seen.add(name);
        }
    }

    private static List<String> copyToList(String[] tokens) {
        List<String> result = new ArrayList<>(tokens.length);
        for (String token : tokens) {
            result.add(token);
        }
        return result;
    }

    private static void validateSingleName(String name) {
        checkEmptyName(name);
        checkWhitespaceOnly(name);
        checkNameLength(name);
    }

    private static void checkEmptyName(String name) {
        if (name.length() == 0) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_EMPTY);
        }
    }

    private static void checkWhitespaceOnly(String name) {
        if (isAllWhitespace(name)) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_ONLY_WHITESPACE);
        }
    }

    private static void checkNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_TOO_LONG);
        }
    }

    private static boolean isAllWhitespace(String name) {
        for (int i = 0; i < name.length(); i++) {
            if (!Character.isWhitespace(name.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 시도 횟수 입력을 정수로 파싱하고 검증한다.
     *
     * 요구 조건:
     * - 정수인지 확인
     * - 1 이상의 값인지 확인
     *
     * 유효하지 않으면 IllegalArgumentException 발생
     */
    public static int parseAndValidateAttemptCount(String rawInput) {
        int attemptCount = parseIntStrict(rawInput);
        checkPositiveAttempt(attemptCount);
        return attemptCount;
    }

    private static int parseIntStrict(String rawInput) {
        try {
            return Integer.parseInt(rawInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ATTEMPT_NOT_A_NUMBER);
        }
    }

    private static void checkPositiveAttempt(int attemptCount) {
        if (attemptCount < 1) {
            throw new IllegalArgumentException(ErrorMessage.ATTEMPT_NOT_POSITIVE);
        }
    }
}
