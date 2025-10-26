package racingcar.domain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import camp.nextstep.edu.missionutils.Randoms;
import racingcar.util.Validator;

public class Cars {
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;
    private static final int DEFAULT_POSITION = 0;

    private final List<Car> carList;

    public Cars(String carNamesInput) {
        List<String> carNames = Arrays.asList(carNamesInput.split(","));
        Validator.validateCarNames(carNames);

        this.carList = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public List<Car> getCarList() {
        return carList;
    }

    public void moveAllCars() {
        for (Car car : carList) {
            int randomNumber = getRandomNumber();
            car.move(randomNumber);
        }
    }

    public List<String> findWinners() {
        int maxPosition = findMaxPosition();

        return carList.stream()
                .filter(car -> car.isAtPosition(maxPosition))
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    private int getRandomNumber() {
        return Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
    }

    private int findMaxPosition() {
        return carList.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(DEFAULT_POSITION);
    }
}
