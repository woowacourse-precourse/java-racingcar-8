package racingcar.controller.dto;

public class CarState {
    private String name;
    private int position;

    public CarState(String name, int position) {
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
