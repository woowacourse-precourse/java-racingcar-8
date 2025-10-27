package racingcar.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import racingcar.model.strategy.MoveStrategy;

public class Cars {
    private static final int START_RANGE = 0;
    private static final int END_RANGE = 9;
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }

    public void moveCars(MoveStrategy moveStrategy) {
        cars.forEach(car -> car.moveForward((moveStrategy)));
    }

    public static Cars fromCarNames(String[] carNames) {
        List<Car> cars = Arrays.stream(carNames)
                .map(Car::from)
                .toList();

        return new Cars(cars);
    }

    public List<CarInfo> getCarInfos() {
        return cars.stream()
                .map(Car::getCarInfo)
                .toList();
    }

    public List<CarInfo> getWinners() {
        List<CarInfo> carInfos = getCarInfos();

        int locationOfWinners = carInfos.stream()
                .mapToInt(CarInfo::location)
                .max()
                .orElse(0);

        List<CarInfo> winners = carInfos.stream()
                .filter(carInfo -> carInfo.location() == locationOfWinners)
                .toList();

        return winners;
    }
}
