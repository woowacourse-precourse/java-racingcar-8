package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import racingcar.constants.GameConstants;

public class RaceGame {

    private final List<Car> cars;
    private final int roundCount;
    private final RandomNumberGenerator randomNumberGenerator;

    public RaceGame(List<Car> cars, int roundCount, RandomNumberGenerator randomNumberGenerator) {
        this.cars = List.copyOf(cars);
        this.roundCount = roundCount;
        this.randomNumberGenerator = randomNumberGenerator;
    }

    public static RaceGame create(List<String> carNames, int rounds) {
        List<Car> cars = carNames.stream().map(Car::create).toList();
        return new RaceGame(cars, rounds, new DefaultRandomNumberGenerator());
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }

    public int getRoundCount() {
        return roundCount;
    }

    public List<Car> playRound() {
        cars.forEach(car -> car.attemptMove(randomNumberGenerator.generate()));
        return getCars();
    }

    public List<Car> findWinners() {
        int maxDistance = cars.stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .toList();
    }

    public interface RandomNumberGenerator {
        int generate();
    }

    private static class DefaultRandomNumberGenerator implements RandomNumberGenerator {
        @Override
        public int generate() {
            return Randoms.pickNumberInRange(GameConstants.MIN_RANDOM, GameConstants.MAX_RANDOM);
        }
    }
}
