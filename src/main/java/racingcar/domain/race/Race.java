package racingcar.domain.race;

import racingcar.domain.car.Cars;
import racingcar.domain.car.MovePolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;

public class Race {
    private final Cars cars;
    private final MovePolicy movePolicy;
    private final RaceExecutor raceExecutor;
    private final List<List<Snapshot>> snapshots = new ArrayList<>();


    public Race(Cars cars, MovePolicy movePolicy, RaceExecutor raceExecutor) {
        this.cars = cars;
        this.movePolicy = movePolicy;
        this.raceExecutor = raceExecutor;
    }

    public RaceResult run(IntSupplier intSupplier) {
        raceExecutor.execute(() -> {
            cars.move(movePolicy, intSupplier);
            snapshots.add(cars.snapshot());
        });
        return new RaceResult(snapshots, cars.winners());
    }
}
