package racingcar.domain;

import java.util.Objects;

public class Name {
    private final String value;

    public Name(String value) {
        String trimmed = normalize(value);
        validateLength(trimmed);
        this.value = trimmed;
    }

    private static String normalize(String raw) {
        Objects.requireNonNull(raw, "이름은 비어있을 수 없습니다.");
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 1~5자여야 합니다.");
        }
        return trimmed;
    }

    private static void validateLength(String s) {
        if (s.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1~5자여야 합니다.");
        }
    }

    public String value() {
        return value;
    }
}
