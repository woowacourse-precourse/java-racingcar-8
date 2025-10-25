package racingcar.support;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class ValidationUtils {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MINIMUM_CAR_COUNT = 2;

    private ValidationUtils() {}

    /**
     * 사용자 입력의 자동차 이름 목록을 파싱하고 검증한다.
     * 요구 조건:
     * - 쉼표(,)로 구분
     * - 최소 2대 이상 존재
     * - 각 이름은 길이 1~5자 (공백 포함 길이 기준)
     * - 공백만으로 이루어진 이름 금지
     * - 빈 이름 금지
     * - 중복 금지
     * 유효하지 않으면 IllegalArgumentException 발생
     */
    public static List<String> parseAndValidateNames(String rawInput) {
        // 1. 쉼표로 split
        String[] tokens = rawInput.split(",");

        // 2. 최소 자동차 대수 확인
        checkMinimumCarCount(tokens);
        // 3. 각 이름 자체의 유효성 확인 (빈 문자열, 공백만, 길이 >5 등)
        checkEachNameValid(tokens);
        // 4. 중복 금지 확인
        checkNoDuplicate(tokens);

        // 5. List<String>으로 변환해 반환 (원본 배열 외부 노출 방지)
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
        result.addAll(Arrays.asList(tokens));
        return result;
    }

    private static void validateSingleName(String name) {
        checkEmptyName(name);
        checkWhitespaceOnly(name);
        checkNameLength(name);
    }

    private static void checkEmptyName(String name) {
        if (name.isEmpty()) {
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
     * 요구 조건:
     * - 정수인지 확인
     * - 1 이상의 값인지 확인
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
