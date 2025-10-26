package racingcar.domain.race.service;

import racingcar.domain.car.Cars;
import racingcar.domain.car.MovePolicy;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.Snapshot;
import racingcar.domain.race.RaceExecutor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;

public class RacingProcess {
    public RaceResult process(Cars cars, RaceExecutor raceExecutor, MovePolicy movePolicy, IntSupplier supplier) {
        List<List<Snapshot>> snapshots = new ArrayList<>();
        raceExecutor.execute(() -> {
            cars.move(movePolicy, supplier);
            snapshots.add(cars.snapshot());
        });
        return new RaceResult(snapshots, cars.winners());
    }
}
