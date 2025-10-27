package racingcar.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }

    public void moveAllCars() {
        cars.stream()
                .filter(Car::isMove)
                .forEach(Car::moveForward);
    }

    public static Cars fromCarNames(String[] carNames) {
        List<Car> cars = Arrays.stream(carNames)
                .map(Car::from)
                .toList();

        return new Cars(cars);
    }

    public void printAllLocation() {
        cars.forEach(Car::printCurrentLocation);
        System.out.println();
    }

    public List<CarInfo> getWinners() {
        List<CarInfo> carInfos = cars.stream()
                .map(Car::getCarInfo)
                .toList();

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
