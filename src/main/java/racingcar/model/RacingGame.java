package racingcar.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RacingGame {

    private final List<Car> carList;
    private final NumberGenerator generator;

    public RacingGame(List<Car> carList, NumberGenerator generator) {
        this.carList = carList;
        this.generator = generator;
    }

    public void playOneRound() {
        for (Car car : carList) {
            int number = generator.pick();
            car.move(number);
        }
    }

    public List<Car> getWinners() {
        int maxPosition = findMaxPositon();
        return findWinners(maxPosition);
    }

    private List<Car> findWinners(int maxPosition) {
        return carList.stream().filter(car -> car.getPosition() == maxPosition).toList();
    }

    private int findMaxPositon() {
        int maxPositon = 0;
        for (Car car : carList) {
            if (maxPositon < car.getPosition()) {
                maxPositon = car.getPosition();
            }
        }
        return maxPositon;
    }

    public List<Car> getCars() {
        return carList;
    }
}
