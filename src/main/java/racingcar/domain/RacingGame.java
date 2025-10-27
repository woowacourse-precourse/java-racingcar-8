package racingcar.domain;


import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;
    private final int totalRounds;

    public RacingGame(List<String> carNames, int totalRounds) {
        this.cars = createCars(carNames);
        this.totalRounds = totalRounds;
    }

    private List<Car> createCars(List<String> carNames) {
        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(new Car(name));
        }
        return carList;
    }

    public void start() {
        for (int round = 1; round <= totalRounds; round++) {
            playRound();
        }
    }

    public void playRound() {
        moveAllCars();
    }

    public int getTotalRounds() {
        return totalRounds;
    }

    private void moveAllCars() {
        for (Car car : cars) {
            car.move();
        }
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }

    public List<String> getWinners() {
        int maxPosition = findMaxPosition();
        return findWinnerNames(maxPosition);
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

    private List<String> findWinnerNames(int maxPosition) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}