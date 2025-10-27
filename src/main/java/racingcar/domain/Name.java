package racingcar.domain;

import java.util.Objects;

public final class Name {
    private final String value;

    private Name(String value) {
        validate(value);
        this.value = value.trim();
    }

    public static Name of(String raw) {
        return new Name(raw);
    }

    private void validate(String s) {
        if (s == null) {
            throw new IllegalArgumentException("이름이 비어 있습니다.");
        }
        String t = s.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException("이름이 공백입니다.");
        }
        if (t.length() > 5) {
            throw new IllegalArgumentException("이름은 5자 이하여야 합니다.");
        }
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Name n && value.equals(n.value));
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}