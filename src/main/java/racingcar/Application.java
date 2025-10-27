package racingcar;

import racingcar.controller.RacingController;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        RacingController controller = new RacingController(new InputView(), new OutputView());
        controller.run();
    }
}
