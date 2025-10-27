package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;
    private final int attemptCount;

    public RacingGame(String[] names, int attemptCount) {
        this.cars = createCars(names);
        this.attemptCount = attemptCount;
    }

    public void startGame(ResultView view) {
        printStartMessage();
        repeatRace(view);
    }

    private List<Car> createCars(String[] names) {
        List<Car> carList = new ArrayList<>();
        for (String name : names) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    private void printStartMessage() {
        System.out.println();
        System.out.println("실행 결과");
    }

    private void repeatRace(ResultView view) {
        for (int i = 0; i < attemptCount; i++) {
            moveAllCars();
            view.printRound(cars);
        }
    }

    private void moveAllCars() {
        for (Car car : cars) {
            car.move();
        }
    }

    public List<String> getWinners() {
        int max = findMaxPosition();
        return collectWinners(max);
    }

    private int findMaxPosition() {
        int max = 0;
        for (Car car : cars) {
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        return max;
    }

    private List<String> collectWinners(int max) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == max) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
