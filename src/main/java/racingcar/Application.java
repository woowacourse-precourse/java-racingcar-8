package racingcar;

import racingcar.domain.MoveStrategy;
import racingcar.domain.RandomMoveStrategy;
import racingcar.io.ConsoleInput;
import racingcar.io.ConsoleOutput;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.simulator.Racing;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        Input input = new ConsoleInput();
        Output output = new ConsoleOutput();
        OutputView view = new OutputView();
        MoveStrategy strategy = new RandomMoveStrategy();
        Racing racing = new Racing(strategy, view, output);
        AppRunner runner = new AppRunner(input, output, racing);
        runner.run();
    }
}
