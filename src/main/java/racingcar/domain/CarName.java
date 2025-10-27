package racingcar.domain;

// domain/CarName.java
public class CarName {
    private static final int MAX_LEN = 5;
    private final String value;

    private CarName(String value) { this.value = value; }

    public static CarName of(String raw) {
        if (raw == null) throw new IllegalArgumentException("name is null");
        String s = raw.trim();
        if (s.isEmpty()) throw new IllegalArgumentException("name is blank");
        if (s.length() > MAX_LEN) throw new IllegalArgumentException("name length > " + MAX_LEN);
        return new CarName(s);
    }

    public String value() { return value; }

    @Override public String toString() { return value; }
}

