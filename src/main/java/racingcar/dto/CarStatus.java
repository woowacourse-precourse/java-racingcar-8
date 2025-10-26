package racingcar.dto;

public class CarStatus {
    private final String name;
    private final int position;

    public CarStatus(String name, int position) {
        this.name = name;
        this.position = position;
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }
}

