package racingcar;

import java.util.regex.Pattern;

public class Validator {
    private static final int MAX_NAME_LENGTH = 5;
    private static final Pattern NUMBER_PATTERN = Pattern.compile("^[0-9]+$");

    /**
     * 자동차 이름들에 대한 유효성을 검사합니다.
     *
     * @param namesInput 사용자가 입력한 자동차 이름 문자열 (예: "pobi,woni,jun")
     */
    public static void validateCarNames(String namesInput) {
        if (namesInput == null || namesInput.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        String[] names = namesInput.split(",");
        if (names.length == 0) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,)로 구분해야 합니다.");
        }

        for (String name : names) {
            validateSingleCarName(name);
        }
    }

    /**
     * 단일 자동차 이름의 유효성을 검사합니다.
     *
     * @param name 개별 자동차 이름
     */
    private static void validateSingleCarName(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다. (예: pobi,,jun)");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다: " + name);
        }
    }

    /**
     * 시도 횟수에 대한 유효성을 검사합니다.
     *
     * @param tryCountInput 사용자가 입력한 시도 횟수 문자열
     */
    public static void validateTryCount(String tryCountInput) {
        if (tryCountInput == null || tryCountInput.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수가 입력되지 않았습니다.");
        }

        // 숫자가 아닌 값이 포함되었는지 확인
        if (!NUMBER_PATTERN.matcher(tryCountInput).matches()) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력 가능합니다.");
        }

        // 0 이하의 값이 입력되었는지 확인
        try {
            int count = Integer.parseInt(tryCountInput);
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
            }
        } catch (NumberFormatException e) {
            // 이 경우는 위에서 이미 걸러지지만, 안전을 위해 추가
            throw new IllegalArgumentException("시도 횟수가 올바른 숫자 형식이 아닙니다.");
        }
    }
}