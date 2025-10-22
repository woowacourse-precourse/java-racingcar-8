package racingcar.model;

import java.util.Comparator;
import java.util.List;

public class RacingService {

    private List<Car> carList;

    public void initCarList(List<String> carNameList) {
        carList = carNameList.stream()
                .map(Car::new)
                .toList();
    }

    public List<Car> getCarList() {
        return carList;
    }

    public void race() {
        carList.forEach(Car::forward);
    }

    public Integer findMaxForwardCount() {
        Car firstWinner = carList.stream()
                .max(compareByForwardCount())
                .orElseThrow(() -> new IllegalArgumentException("우승자가 존재하지 않습니다."));
        return firstWinner.getForwardCount();
    }

    public List<String> findWinners(Integer maxForwardCount) {
        return carList.stream()
                .filter(car -> car.getForwardCount().equals(maxForwardCount))
                .map(Car::getName)
                .toList();
    }

    private static Comparator<Car> compareByForwardCount() {
        return Comparator.comparing(Car::getForwardCount);
    }
}
