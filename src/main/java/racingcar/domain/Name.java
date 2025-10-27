package racingcar.domain;

import java.util.Objects;

public final class Name {
    private static final int MIN = 1;
    private static final int MAX = 5;

    private final String value;

    private Name(String value) {
        this.value = value;
    }

    public static Name of (String raw) {
        if (raw == null) {
            throw new IllegalArgumentException();
        }

        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException();
        }
        if (trimmed.length() < MIN || trimmed.length() > MAX) {
            throw new IllegalArgumentException();
        }
        if (trimmed.contains(" ")) {
            throw new IllegalArgumentException();
        }
        return new Name (trimmed);
    }

    public String value() {
        return value;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Name)){
            return false;
        }
        Name name = (Name) o;
        return Objects.equals(value, name.value);
    }

    public int hashCode() {
        return Objects.hash(value);
    }
}
