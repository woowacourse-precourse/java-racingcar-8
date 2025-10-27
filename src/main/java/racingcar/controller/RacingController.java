package racingcar.controller;

import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

public class RacingController {
    private final ConsoleInput input;
    private final ConsoleOutput output;

    public RacingController(ConsoleInput input, ConsoleOutput output) {
        this.input = input;
        this.output = output;
    }

    public void run() {
        output.println("실행 결과");
    }
}