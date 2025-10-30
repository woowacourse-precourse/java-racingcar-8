package racingcar;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

import java.util.List;

public class Cars {

    private final List<Car> cars;

    // Production
    public static Cars fromNames(List<String> names) {
        List<Car> carEntry = names.stream()
                .map(Car::new)
                .toList();

        return new Cars(carEntry);
    }

    // Test
    Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void moveAll() {
        cars.forEach(car -> {
            int randomNumber = pickNumberInRange(0, 9);
            car.move(randomNumber);
        });
    }

    public List<String> getRoundStatus() {
        return cars.stream()
                .map(Car::toString)
                .toList();
    }

    public List<String> findWinnerNames() {
        final int maxPosition = findMaxPosition();
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();
    }

    private int findMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

}
