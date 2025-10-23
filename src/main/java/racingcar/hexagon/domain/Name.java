package racingcar.hexagon.domain;

public record Name(String value) {

    public static Name of(String value) {
        return new Name(value);
    }

    public Name {
        assertNotBlank(value);
        assertNotExcessLength(value);
    }

    private void assertNotBlank(String value) {
        if (value.isBlank()) {
            throw new IllegalArgumentException("이름은 공란일 수 없습니다");
        }
    }

    private void assertNotExcessLength(String value) {
        if (value.length() > 5) {
            throw new IllegalArgumentException("이름은 5자를 초과할 수 없습니다 : " + value);
        }
    }
}
