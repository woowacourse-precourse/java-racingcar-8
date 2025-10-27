package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class Cars {
    private final List<Car> cars;

    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;

    private Cars(List<Car> cars) {
        this.cars = cars;
    }

    public static Cars from(String[] carNames) {
        List<Car> carList = Arrays.stream(carNames)
                .map(Car::new)
                .collect(Collectors.toList());
        return new Cars(carList);
    }

    public void playSingleRound() {
        cars.forEach(car ->
                car.moveIf(pickNumberInRange(RANDOM_MIN, RANDOM_MAX))
        );
    }

    public List<String> getCarStatuses() {
        return cars.stream()
                .map(Car::printStatus)
                .collect(Collectors.toList());
    }

    public List<String> getWinnerNames() {
        int maxLocation = findMaxLocation();

        return cars.stream()
                .filter(car -> car.getLocation() == maxLocation)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    private int findMaxLocation(){
        return cars.stream()
                .mapToInt(Car::getLocation)
                .max()
                .orElse(0);
    }
}
