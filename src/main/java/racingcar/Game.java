package racingcar;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

import java.util.List;

public class Game {

    public List<Car> startGame(List<Car> cars, int number) {
        cars = playGame(number, cars);
        int maxDistance = maxDistance(cars);
        return winnerSelection(cars, maxDistance);
    }


    public int pickRandomNumber() {
        return pickNumberInRange(0, 9);
    }

    public List<Car> playGame(int count, List<Car> cars) {
        while (count > 0) {
            cars.stream()
                    .filter(car -> pickRandomNumber() >= 4)
                    .forEach(Car::move);
            count--;
        }
        return cars;
    }

    public List<Car> winnerSelection(List<Car> cars, int maxDistance) {
        return cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .toList();
    }

    public int maxDistance(List<Car> cars) {
        return cars.stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElse(0);

    }
}
