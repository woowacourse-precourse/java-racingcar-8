package racingcar.domain.car;

public class CarNameValidator {
    private CarNameValidator() {}

    public static String normalize(String name) {
        return name == null ? null : name.trim();
    }

    public static void validate(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }
}