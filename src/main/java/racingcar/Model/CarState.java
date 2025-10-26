package racingcar.Model;

public final class CarState {
    private final String name;
    private final Integer position;

    public CarState(String name, Integer position) {
        this.name = name;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public Integer getPosition() {
        return position;
    }
}
