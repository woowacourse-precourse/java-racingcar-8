package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Arrays;
import java.util.List;

public class Racing {

    private final List<Car> cars;
    private final int roundCount;
    private final static String NAME_DELIMITER = ",";

    public Racing(List<Car> cars, int roundCount) {
        this.cars = cars;
        this.roundCount = roundCount;
    }

    public List<Car> getCars() {
        return cars;
    }

    public int getRoundCount() {
        return roundCount;
    }

    public Racing playRound() {
        List<Car> movedCars = cars.stream()
                .map(this::moveCar)
                .toList();
        return new Racing(movedCars, roundCount);
    }

    private Car moveCar(Car car) {
        if (Randoms.pickNumberInRange(0, 9) >= 4) {
            return car.increaseMoveCount();
        }
        return car;
    }

    public static Racing fromInput(String names, String round) {
        List<Car> cars = Arrays.stream(names.split(NAME_DELIMITER))
                .map(name -> new Car(name, 0))
                .toList();
        int roundCount = Integer.parseInt(round);

        return new Racing(cars, roundCount);
    }
}
