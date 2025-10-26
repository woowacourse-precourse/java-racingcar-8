package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> carList;

    public Cars(List<String> names) {
        this.carList = names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public void moveAll() {
        carList.forEach(car -> car.move(generateRandomPower()));
    }

    private int generateRandomPower() {
        return Randoms.pickNumberInRange(0, 9);
    }

    public List<String> findWinners() {
        int maxPosition = findMaxPosition();

        return carList.stream()
                .filter(car -> car.isAt(maxPosition))
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    private int findMaxPosition() {
        int maxPosition = 0;
        for (Car car : carList) {
            maxPosition = car.findMaxPosition(maxPosition);
        }
        return maxPosition;
    }

    public List<Car> getCarList() {
        return carList;
    }
}
