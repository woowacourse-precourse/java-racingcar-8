package racingcar.car;

import static racingcar.car.CarConstants.CAR_NAME_DELIMITER;
import static racingcar.errorMessage.CarErrorMessage.DUPLICATE_CAR_NAME;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.move.Move;

public class Cars {
    private final List<Car> cars;
    private final Set<String> carNames;
    private final Move move;

    public Cars(Move move) {
        cars = new ArrayList<>();
        carNames = new HashSet<>();
        this.move = move;
    }

    public void createCars(String carNamesInput) {
        String[] carNames = carNamesInput.split(CAR_NAME_DELIMITER);

        for (String carName : carNames) {
            validateDuplicateCarName(carName);
            cars.add(new Car(carName, move));
        }
    }

    public void racingOneChapter() {
        for (Car car : cars) {
            car.move();
        }
    }

    private void validateDuplicateCarName(String carName) {
        if (carNames.contains(carName)) {
            throw new IllegalArgumentException(DUPLICATE_CAR_NAME);
        }
        carNames.add(carName);
    }

    public List<CarScoreInfo> toScoreInfos() {
        return cars.stream()
                .map(car -> new CarScoreInfo(car.getName(), car.getScore()))
                .toList();
    }

    public List<String> findWinners() {
        int maxScore = cars.stream()
                .mapToInt(Car::getScore)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getScore() == maxScore)
                .map(Car::getName)
                .toList();
    }

}
