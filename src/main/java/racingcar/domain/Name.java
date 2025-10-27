package racingcar.domain;

public class Name {
    private static final Integer NAME_LENGTH_LIMIT = 5;

    private final String carName;

    private Name(String carName) {
        validateNotEmpty(carName);
        validateNoWhiteSpace(carName);
        validateMaxLength(carName);

        this.carName = carName;
    }

    public static Name create(String name) {
        return new Name(name);
    }

    public String getCarName() {
        return carName;
    }

    private void validateNotEmpty(String carName) {
        if (carName == null || carName.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은  비어있습니다.");
        }
    }

    private void validateNoWhiteSpace(String carName) {
        if (carName.chars().anyMatch(Character::isWhitespace)) {
            throw new IllegalArgumentException("자동차 이름에 공백이 포함될 수 없습니다.");
        }
    }

    private void validateMaxLength(String carName) {
        if (carName.length() > NAME_LENGTH_LIMIT) {
            throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
        }
    }
}
