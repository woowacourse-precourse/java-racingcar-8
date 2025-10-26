package racingcar.domain;

public class CarDto {
    private final String carName;

    private final int carMoveCount;

    public CarDto(String name, int moveCount) {
        this.carName = name;
        this.carMoveCount = moveCount;
    }

    public String getCarName() {
        return carName;
    }

    public int getCarMoveCount() {
        return carMoveCount;
    }
}
