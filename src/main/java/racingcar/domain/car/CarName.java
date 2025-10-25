package racingcar.domain.car;

public class CarName {
    private final String name;

    public CarName(String name) {
        validate(name);
        this.name = name;
    }

    private void validate(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
        if (name.contains(",")) {
            throw new IllegalArgumentException("자동차 이름에는 쉼표가 포함될 수 없습니다.");
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
