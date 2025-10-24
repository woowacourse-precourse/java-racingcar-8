package racingcar.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.exception.EmptyCarNameException;
import racingcar.exception.InvalidCarNameLengthException;
import racingcar.model.Car;

public class RacingCarServiceImpl implements RacingCarService {

    private final String DELEMETER = ",";

    @Override
    public List<Car> parseCarNames(String carName) {
        String[] carNames = carName.split(DELEMETER);
        List<Car> cars = new ArrayList<>();

        for (String name : carNames) {
            validateCarName(name);
            cars.add(new Car(name, 0));
        }

        return cars;
    }

    @Override
    public List<List<Car>> race(int number, List<Car> cars) {
        List<List<Car>> roundResults = new ArrayList<>();
        for (int i = 0; i < number; i++) {
            moveCars(cars);
            roundResults.add(roundResult(cars));
        }
        return roundResults;
    }

    @Override
    public List<Car> findWinners(List<Car> cars) {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        List<Car> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car);
            }
        }
        return winners;
    }

    private void moveCars(List<Car> cars) {
        for (Car car : cars) {
            car.move();
        }
    }

    private List<Car> roundResult(List<Car> cars) {
        List<Car> result = new ArrayList<>();
        for (Car car : cars) {
            result.add(new Car(car.getCarName(), car.getPosition()));
        }
        return result;
    }

    private void validateCarName(String carName) {
        if (carName.isBlank()) {
            throw new EmptyCarNameException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (carName.length() > 5) {
            throw new InvalidCarNameLengthException("차 이름은 5자 이하여야 합니다.");
        }
    }
}
