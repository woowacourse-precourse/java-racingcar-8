package racingcar.simulator;

import racingcar.domain.Car;
import racingcar.domain.MoveStrategy;
import racingcar.domain.RacingCars;
import racingcar.domain.RandomMoveStrategy;
import racingcar.io.ConsoleOutput;
import racingcar.io.Output;
import racingcar.view.OutputView;

public class Racing {
    private final MoveStrategy strategy;
    private final OutputView outputView;
    private final Output output;

    public Racing(MoveStrategy strategy, OutputView outputView, Output output) {
        this.strategy = strategy;
        this.outputView = outputView;
        this.output = output;
    }

    public void race(RacingCars cars, int count) {
        output.println(outputView.startMessage());
        for (int round = 1; round <= count; round++) {
            cars.moveAll(strategy);
            output.println(outputView.roundResult(cars));
        }
        output.println(outputView.winners(cars.findWinners()));
    }
}
