package racingcar.model;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import racingcar.model.dto.CarSnapshot;
import racingcar.model.dto.GameSnapshot;
import racingcar.model.dto.RoundSnapshot;

public class RacingGame {
    private static final int MOVE_STANDARD = 4;
    private final NumberGenerator numberGenerator;
    private final List<Car> cars;

    public RacingGame(NumberGenerator numberGenerator, List<String> carNames) {
        this.numberGenerator = numberGenerator;

        cars = carNames.stream()
                .map(CarName::new)
                .map(Car::new)
                .toList();
    }

    public GameSnapshot playRounds(PlayCount playCount) {
        List<RoundSnapshot> roundSnapshots = new ArrayList<>();

        for (int round = 0; round < playCount.count(); round++) {
            playRound();
            roundSnapshots.add(getRoundSnapshot());
        }

        return new GameSnapshot(roundSnapshots);
    }

    private void playRound() {
        for (Car car : cars) {
            moveIfPossible(car);
        }
    }

    private void moveIfPossible(Car car) {
        int generatedNumber = numberGenerator.generate(0, 9);
        if (generatedNumber >= MOVE_STANDARD) {
            car.move();
        }
    }

    public List<String> getFirstPlaceCars() {
        BigInteger maxPosition = findMaxPosition();

        return cars.stream()
                .map(Car::getSnapshot)
                .filter(snapshot -> snapshot.position().equals(maxPosition))
                .map(CarSnapshot::name)
                .toList();
    }

    private BigInteger findMaxPosition() {
        return cars.stream()
                .map(Car::getSnapshot)
                .map(CarSnapshot::position)
                .max(BigInteger::compareTo)
                .orElse(BigInteger.ZERO);
    }

    private RoundSnapshot getRoundSnapshot() {
        List<CarSnapshot> carSnapshots = cars.stream()
                .map(Car::getSnapshot)
                .toList();
        return new RoundSnapshot(carSnapshots);
    }
}
