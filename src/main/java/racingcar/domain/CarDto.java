package racingcar.domain;

public class CarDto {
    private final String carName;

    private final int carMoveCount;

    private final boolean winner;

    public CarDto(String name, int moveCount, boolean winner) {
        this.carName = name;
        this.carMoveCount = moveCount;
        this.winner = winner;
    }

    public String getCarName() {
        return carName;
    }

    public int getCarMoveCount() {
        return carMoveCount;
    }

    public boolean isWinner() {
        return winner;
    }
}
