// racingcar/controller/RaceController.java
package racingcar.controller;

import java.util.Arrays;
import java.util.List;
import racingcar.domain.Grid;
import racingcar.domain.NumberSource;
import racingcar.domain.Race;
import racingcar.domain.value.CarName;
import racingcar.domain.value.Rounds;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.domain.Car;

public class RaceController {
    private final Input in;
    private final Output out;
    private final NumberSource numberSource;

    public RaceController(Input in, Output out, NumberSource numberSource) {
        this.in = in;
        this.out = out;
        this.numberSource = numberSource;
    }

    public void run() {
        Context ctx = prepareDomain();
        executeRace(ctx.race(), ctx.rounds());
    }

    private Context prepareDomain() {
        String[] nameTokens = in.readCarNames();
        int roundsNumber = in.readRoundsNumber();

        List<Car> cars = Arrays.stream(nameTokens)
                .map(CarName::new)
                .map(Car::new)
                .toList();

        Grid grid = new Grid(cars);
        Rounds rounds = new Rounds(roundsNumber);
        Race race = new Race(grid, numberSource);
        return new Context(race, rounds);
    }

    private void executeRace(Race race, Rounds rounds) {
        out.showStart();
        for (int i = 0; i < rounds.getValue(); i++) {
            race.advanceRound();
            out.showRound(race.entries());
        }
        out.showWinners(race.winners());
    }

    private record Context(Race race, Rounds rounds) {
    }
}
