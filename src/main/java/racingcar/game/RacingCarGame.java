package racingcar.game;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;
import racingcar.parser.CarNameInputParser;

import java.util.List;

public class RacingCarGame {

    private List<Car> cars;

    public void createCar(String readCarName) {
        List<String> names = CarNameInputParser.defaultParser(readCarName);
        cars = names.stream()
                .map(Car::new)
                .toList();
    }

    public List<Car> randomMove(int min, int max) {
        cars.stream()
                .forEach((car) -> {
                    if (randomNumber(min, max) >= 4) {
                        car.plusMoveCount();
                    }
                });
        return getCars();
    }

    public List<Car> getWinnerList() {

        int maxMoveCount = getMaxMoveCount();

        return cars.stream()
                .filter((car -> car.getMoveCount() == maxMoveCount))
                .toList();
    }

    private int getMaxMoveCount() {
        return cars.stream()
                .mapToInt(Car::getMoveCount)
                .max()
                .orElseThrow(IllegalArgumentException::new);
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }

    private int randomNumber(int min, int max) {
        return Randoms.pickNumberInRange(min, max);
    }

}
