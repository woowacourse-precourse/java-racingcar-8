package racingcar;

import racingcar.app.RacingProcessor;
import racingcar.io.ConsoleIO;
import racingcar.policy.impl.DefaultMovePolicy;
import racingcar.policy.impl.RandomNumberGenerator;

public class Application {

    public static void main(String[] args) {
        RacingProcessor.run(
                new ConsoleIO(),
                new RandomNumberGenerator(),
                new DefaultMovePolicy()
        );
    }
}
