package racingcar;

import java.util.List;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.parser.NameParser;
import racingcar.validate.NumberValidate;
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
        List<String> cars = NameParser.parse(input.readLine());
        output.println(Prompt.TRY);
        int count = NumberValidate.count(input.readLine());
        output.println(String.valueOf(cars));
        output.println(String.valueOf(count));
    }

}
