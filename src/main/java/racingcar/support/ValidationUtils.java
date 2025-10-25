package racingcar.support;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class ValidationUtils {

    private static final int MAX_NAME_LENGTH = 5;

    private ValidationUtils() {
        // 유틸 클래스이므로 인스턴스화 방지
    }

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

        // 1. 최소 2대 확인
        if (tokens.length < 2) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_MINIMUM_COUNT);
        }

        // 2. 각 이름 검증 + 중복 확인
        Set<String> seen = new HashSet<>();
        List<String> result = new ArrayList<>();

        for (String name : tokens) {
            validateSingleName(name);

            if (seen.contains(name)) {
                throw new IllegalArgumentException(ErrorMessage.CAR_NAME_DUPLICATED);
            }
            seen.add(name);
            result.add(name); // trim 하지 않고 그대로 저장
        }

        return result;
    }

    private static void validateSingleName(String name) {
        // 빈 문자열 "" 금지
        if (name.length() == 0) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_EMPTY);
        }

        // 공백만으로만 이루어진 문자열 금지
        if (isAllWhitespace(name)) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_ONLY_WHITESPACE);
        }

        // 길이 제한: 1~5자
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
        final int attemptCount;

        try {
            attemptCount = Integer.parseInt(rawInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ATTEMPT_NOT_A_NUMBER);
        }

        if (attemptCount < 1) {
            throw new IllegalArgumentException(ErrorMessage.ATTEMPT_NOT_POSITIVE);
        }

        return attemptCount;
    }
}
