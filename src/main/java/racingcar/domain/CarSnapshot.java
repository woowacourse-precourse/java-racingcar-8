package racingcar.domain;

public final class CarSnapshot {
    private final String name;
    private final int position;

    public CarSnapshot(String name, int position) {
        this.name = name;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
