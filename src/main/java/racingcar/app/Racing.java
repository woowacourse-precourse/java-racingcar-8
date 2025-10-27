package racingcar.app;

import racingcar.cars.Car;
import racingcar.cars.Cars;
import racingcar.error.ErrorMessage;

public class Racing {
    private final InputCars inputCars = new InputCars();
    private final OutputCars outputCars = new OutputCars();

    public void run() {
        Cars cars = new Cars(participateCars());
        int raceCount = getRaceCount();

        runGames(cars, raceCount);
        endGame(cars.getWinningCarNames());
    }

    private Car[] participateCars() {
        String[] carNames = inputCars.inputCarName();
        Car[] carList = new Car[carNames.length];
        for (int i = 0; i < carNames.length; i++) {
            carList[i] = Car.nameOf(carNames[i]);
        }
        return carList;
    }

    private int getRaceCount() {
        int raceCount = inputCars.inputRaceCount();
        if (raceCount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVAILD_RACECOUNT.getMessage());
        }
        return raceCount;
    }

    private void runGames(Cars cars, int raceCount) {
        outputCars.printGameStart();
        for (int i = 0; i < raceCount; i++) {
            cars.moveCars();
            displayData(cars.getCars());
        }
    }

    private void displayData(Car[] cars) {
        outputCars.printResult(cars);
    }

    private void endGame(String[] carNames) {
        outputCars.printWinner(carNames);
    }
}
