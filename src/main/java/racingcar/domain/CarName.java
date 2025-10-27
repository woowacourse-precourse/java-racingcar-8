package racingcar.domain;

public final class CarName {
    private final String value;
    public CarName(String raw) {
        String v = raw == null ? "" : raw.trim();
        if (v.isEmpty() || v.length() > 5) {
            throw new IllegalArgumentException("invalid name: " + raw);
        }
        this.value = v;
    }
    public String value() { return value; }
}