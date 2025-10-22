package racingcar;

import racingcar.app.RacingProcessor;
import racingcar.io.ConsoleIO;

public class Application {
    public static void main(String[] args) {
        RacingProcessor.run(new ConsoleIO());
    }
}
