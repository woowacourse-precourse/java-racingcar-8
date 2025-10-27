package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Cars {
    private static final int START_RANGE = 0;
    private static final int END_RANGE = 9;
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }

    public void moveAllCars() {
        cars.stream()
                .filter(car->Randoms.pickNumberInRange(START_RANGE, END_RANGE) >= 4)
                .forEach(Car::moveForward);
    }

    public static Cars fromCarNames(String[] carNames) {
        List<Car> cars = Arrays.stream(carNames)
                .map(Car::from)
                .toList();

        return new Cars(cars);
    }

    public List<CarInfo> getAllCarInfos() {
        return cars.stream()
                .map(Car::getCarInfo)
                .toList();
    }

    public List<CarInfo> getWinners() {
        List<CarInfo> carInfos = getAllCarInfos();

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
