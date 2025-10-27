package racingcar.domain;

import racingcar.domain.generator.NumberGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Race {

    private final Cars cars;
    private final int attemptCount;
    private final NumberGenerator numberGenerator;
    private final MoveRule moveRule;

    private final List<RoundSnapshot> roundSnapshots = new ArrayList<>();

    public Race(
            Cars cars,
            int attemptCount,
            NumberGenerator numberGenerator,
            MoveRule moveRule
    ) {
        this.cars = cars;
        this.attemptCount = attemptCount;
        this.numberGenerator = numberGenerator;
        this.moveRule = moveRule;
    }

    public void play() {
        for (int round = 0; round < attemptCount; round++) {
            playSingleRound();
            takeSnapshot();
        }
    }

    private void playSingleRound() {
        List<Boolean> moveFlags = decideMovementsForAllCars();
        cars.advanceAll(moveFlags);
    }

    private List<Boolean> decideMovementsForAllCars() {
        List<Boolean> moveFlags = new ArrayList<>(cars.size());
        for (Car car : cars.getCarsView()) {
            int number = numberGenerator.next();
            boolean canMove = moveRule.canMove(number);
            moveFlags.add(canMove);
        }
        return moveFlags;
    }

    private void takeSnapshot() {
        List<CarSnapshot> carSnapshots = cars.snapshot();
        roundSnapshots.add(new RoundSnapshot(carSnapshots));
    }

    public List<RoundSnapshot> getRoundSnapshots() {
        return Collections.unmodifiableList(roundSnapshots);
    }
}
