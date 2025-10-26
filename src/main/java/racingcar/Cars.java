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

    public List<Car> getCarList() {
        return carList;
    }
}
