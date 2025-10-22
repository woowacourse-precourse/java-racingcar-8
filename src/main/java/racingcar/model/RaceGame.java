package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.constants.GameConstants;

public class RaceGame {

    private final List<Car> cars;
    private final int roundCount;

    private RaceGame(List<Car> cars, int roundCount) {
        this.cars = cars;
        this.roundCount = roundCount;
    }

    public static RaceGame create(List<String> carNames, int rounds) {
        List<Car> cars = createCarsFromNames(carNames);
        validateRoundCount(rounds);
        return new RaceGame(cars, rounds);
    }

    public List<Car> getCars() {
        return cars;
    }

    public void play() {
        for (int i = 0; i < roundCount; i++) {
            playRound();
        }
    }

    public List<Car> findWinners() {
        int maxDistance = cars.stream()
                .mapToInt(Car::getDistance).max().orElse(0);

        return cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .toList();
    }

    private static List<Car> createCarsFromNames(List<String> carNames) {
        validateNoDuplicateNames(carNames);

        return carNames.stream()
                .map(Car::create)
                .toList();
    }

    private static void validateNoDuplicateNames(List<String> carNames) {
        Set<String> nameSet = new HashSet<>();
        for (String name : carNames) {
            if (!nameSet.add(name)) {
                throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다: " + name);
            }
        }
    }

    private static void validateRoundCount(int rounds) {
        if (rounds < 1) {
            throw new IllegalArgumentException("시도 횟수는 1을 넘어야 합니다.");
        }
    }

    private void playRound() {
        cars.forEach(car -> {
            car.attemptMove(getRandomNumber());
        });
    }

    private int getRandomNumber() {
        return Randoms.pickNumberInRange(GameConstants.MIN_RANDOM, GameConstants.MAX_RANDOM);
    }
}
