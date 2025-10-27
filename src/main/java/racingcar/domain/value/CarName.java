package racingcar.domain.value;

public class CarName {
    private static final int MAX_LENGTH = 5;
    private final String value;

    public CarName(String raw) {
        String normalized = normalize(raw);
        validate(normalized);
        this.value = normalized;
    }

    private String normalize(String raw) {
        if (raw == null) {
            return null;
        }
        return raw.trim();
    }

    private void validate(String value) {
        if (value == null) {
            throw new IllegalArgumentException("자동차 이름은 null일 수 없습니다.");
        }
        if (value.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
        }
    }

    public String getValue() {
        return value;
    }
}