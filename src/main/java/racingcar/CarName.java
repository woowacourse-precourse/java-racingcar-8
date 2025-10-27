package racingcar;

public class CarName {

    private final String name;

    private CarName(final String name) {
        this.name = name;
    }

    public static CarName of(final String name) {
        validateCarName(name);
        return new CarName(name.trim());
    }

    private static void validateCarName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("유효하지 않은 자동차 이름 입니다. : " + name);
        }

        if (name.trim().length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 양 끝 공백을 제외한 5자 이하만 가능합니다. : " + name);
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
