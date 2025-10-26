package racingcar;

import java.util.HashSet;
import java.util.Set;

public class Validator {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_TRY_COUNT = 1;

    /**
     * 자동차 이름 전체 문자열의 유효성을 검사합니다.
     * @param carNames "pobi,woni,jun"과 같은 쉼표로 구분된 문자열
     */
    public static void validateCarNames(String carNames) {
        if (carNames == null || carNames.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }

        String[] names = carNames.split(",", -1); // 마지막 빈 문자열도 포함하여 검사
        if (names.length == 0) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }

        Set<String> uniqueNames = new HashSet<>();
        for (String name : names) {
            validateSingleCarName(name);
            if (!uniqueNames.add(name)) {
                // 중복된 이름 검사 (요구사항에는 없지만, 추가하면 좋은 방어 로직)
                // throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
            }
        }
    }

    /**
     * 자동차 이름 하나의 유효성을 검사합니다.
     * @param name 개별 자동차 이름 (예: "pobi")
     */
    private static void validateSingleCarName(String name) {
        String trimmedName = name.trim();
        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if (trimmedName.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    /**
     * 시도 횟수 문자열의 유효성을 검사하고 숫자로 변환합니다.
     * @param tryCountInput 사용자가 입력한 시도 횟수 문자열 (예: "5")
     * @return 유효성이 검증된 숫자 (예: 5)
     */
    public static int parseTryCount(String tryCountInput) {
        int tryCount;
        try {
            tryCount = Integer.parseInt(tryCountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수는 숫자여야 합니다.");
        }

        if (tryCount < MIN_TRY_COUNT) {
            throw new IllegalArgumentException("시도할 횟수는 1 이상의 숫자여야 합니다.");
        }
        return tryCount;
    }
}