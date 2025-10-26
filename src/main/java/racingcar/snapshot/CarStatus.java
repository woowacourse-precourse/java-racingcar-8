package racingcar.snapshot;

public record CarStatus(String name, int position) {
    public String format() {
        return name + " : " + "-".repeat(position);
    }
}
