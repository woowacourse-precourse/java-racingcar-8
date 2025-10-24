package racingcar;

import java.util.List;
import racingcar.domain.RacingCars;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.parser.NameParser;
import racingcar.simulator.Racing;
import racingcar.validate.NameValidate;
import racingcar.validate.NumberValidate;
import racingcar.view.OutputView;
import racingcar.view.Prompt;

public class AppRunner {
    private final Input input;
    private final Output output;
    private final Racing racing;

    public AppRunner(Input input, Output output, Racing racing) {
        this.input = input;
        this.output = output;
        this.racing = racing;
    }

    public void run() {
        output.println(Prompt.NAME);
        List<String> names = NameParser.parse(input.readLine());
        NameValidate.uniqueCheck(names);
        RacingCars racingCars = new RacingCars(names);

        output.println(Prompt.TRY);
        int round = NumberValidate.count(input.readLine());

        racing.race(racingCars, round);
    }

}
