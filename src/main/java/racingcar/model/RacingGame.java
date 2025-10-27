package racingcar.model;

public class RacingGame {
    private final Car[] cars;
    private final int roundCount;

    public RacingGame(Car[] cars, int roundCount) {
        this.cars = cars;
        this.roundCount = roundCount;
    }

    public Car[] getCars() {
        return cars;
    }

    public int getRoundCount() {
        return roundCount;
    }

    public void playGame() {
        for (int i = 0; i < roundCount; i++) {
            moveAllCars();
        }
    }

    private void moveAllCars() {
        for (Car car : cars) {
            car.move();
        }
    }
}
