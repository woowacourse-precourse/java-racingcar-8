package racingcar;

import racingcar.controller.RacingController;
import racingcar.util.Parser;
import racingcar.view.Input;
import racingcar.view.Output;

public class Application {
    public static void main(String[] args) {
        Input input = new Input();
        Output output = new Output();
        Parser parser = new Parser();

        RacingController racingController = new RacingController(input, output, parser);
        racingController.start();
    }
}
