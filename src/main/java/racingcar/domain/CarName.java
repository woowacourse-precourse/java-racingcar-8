package racingcar.domain;

public class CarName {
    private static final String NAME_LENGTH_ERROR = "자동차 이름의 길이는 1이상 5이하여야합니다.";
    private static final String NAME_BLANK_ERROR = "자동차 이름은 공백일 수 없습니다.";
    private static final int MAX_LENGTH = 5;

    private final String name;

    public CarName(String name) {
        validateAll(name);
        this.name = name;
    }

    private void validateAll(String name) {
        validateNameLength(name);
        validateIsBlank(name);
    }

    private void validateNameLength(String name) {
        if (name.isEmpty() || name.length() > MAX_LENGTH) {
            throw new IllegalArgumentException(NAME_LENGTH_ERROR);
        }
    }

    private void validateIsBlank(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(NAME_BLANK_ERROR);
        }
    }

    public String getName() {
        return name;
    }
}
