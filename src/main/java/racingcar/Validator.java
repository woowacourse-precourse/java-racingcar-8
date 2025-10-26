package racingcar;

public class Validator {

    private static final int MAX_NAME_LENGTH = 5;

    /**
     * 자동차 이름 문자열 전체를 검증합니다.
     * @param carNames 쉼표로 구분된 자동차 이름 문자열
     */
    public static void validateCarNames(String carNames) {
        if (carNames == null || carNames.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        String[] names = carNames.split(",");
        if (names.length == 0) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        for (String name : names) {
            // "pobi,,jun" 같은 입력을 걸러내기 위해 trim() 전에 검사합니다.
            validateSingleCarName(name);
        }
    }

    /**
     * 자동차 이름 하나를 검증합니다.
     * @param name 개별 자동차 이름
     */
    private static void validateSingleCarName(String name) {
        // "pobi, ,jun" 같은 입력을 걸러내기 위해 trim() 후에 검사합니다.
        String trimmedName = name.trim();
        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if (trimmedName.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    /**
     * 시도 횟수 문자열을 검증합니다.
     * @param tryCountInput 사용자가 입력한 시도 횟수 문자열
     */
    public static void validateTryCount(String tryCountInput) {
        if (tryCountInput == null || tryCountInput.isBlank()) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
        try {
            int count = Integer.parseInt(tryCountInput);
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}