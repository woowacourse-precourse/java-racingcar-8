package racingcar.domain.race.service;

import racingcar.domain.car.Cars;
import racingcar.domain.car.MovePolicy;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.Snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;

public class RacingProcess {
    public RaceResult process(Cars cars, int tryCount, MovePolicy movePolicy, IntSupplier supplier) {
        List<List<Snapshot>> snapshots = new ArrayList<>();
        for (int i = 0; i < tryCount; i++) {
            cars.move(movePolicy, supplier);
            List<Snapshot> snapshot = cars.snapshot();
            snapshots.add(snapshot);
        }
        List<String> winners = cars.winners();
        return new RaceResult(snapshots, winners);
    }
}
