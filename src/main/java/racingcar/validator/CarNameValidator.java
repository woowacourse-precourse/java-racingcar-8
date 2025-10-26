package racingcar.validator;

// 자동차 이름의 유효성을 검증하는 클래스
public class CarNameValidator {
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_NAME_LENGTH = 1;

    // 자동차 이름이 유효한지 검증
    public static void validate(String name) {
        validateNotEmpty(name);
        validateLength(name);
    }

    // 이름이 null이거나 비어있지 않은지 검증
    private static void validateNotEmpty(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
    }

    // 이름 길이가 1~5자 사이인지 검증
    private static void validateLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
        if (name.length() < MIN_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 최소 1자 이상이어야 합니다.");
        }
    }
}

