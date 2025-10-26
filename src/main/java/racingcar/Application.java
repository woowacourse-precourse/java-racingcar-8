package racingcar;

import racingcar.controller.CarRaceRunner;
import racingcar.io.InputHandler;
import racingcar.io.OutputHandler;
import racingcar.policy.MoveStrategy;
import racingcar.policy.RandomMoveStrategy;

public class Application {

    public static void main(String[] args) {

        InputHandler inputHandler = new InputHandler();
        OutputHandler outputHandler = new OutputHandler();
        MoveStrategy moveStrategy = new RandomMoveStrategy();

        CarRaceRunner carRaceRunner = new CarRaceRunner(inputHandler, outputHandler, moveStrategy);

        carRaceRunner.run();
    }
}
