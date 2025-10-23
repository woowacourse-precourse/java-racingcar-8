package racingcar;

import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.view.Prompt;

public class AppRunner {
    private final Input input;
    private final Output output;

    public AppRunner(Input input, Output output) {
        this.input = input;
        this.output = output;
    }

    public void run() {
        output.println(Prompt.NAME);
        String names = input.readLine();
        output.println(Prompt.TRY);
        String tries = input.readLine();
        output.println(names);
        output.println(tries);
    }

}
