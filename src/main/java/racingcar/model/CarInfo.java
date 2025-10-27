package racingcar.model;

public record CarInfo(
        String name,
        int location
) {
    public static CarInfo of(String name, int location) {
        return new CarInfo(name, location);
    }
}
