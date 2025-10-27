package racingcar.validator;

public class CarNameValidator {

    private static final int MAX_NAME_LENGTH = 5;

    private CarNameValidator() {
    }

    public static void validate(String rawName) {
        if (rawName == null) {
            throw new IllegalArgumentException("자동차 이름은 null일 수 없습니다.");
        }

        String name = rawName.replaceAll(" ", "");

        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있을 수 없습니다.");
        }

        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }
}