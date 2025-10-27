package racingcar;

public record Name(String value) {
    public Name(final String value) {
        this.value = value.trim();
    }
}
