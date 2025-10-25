package racingcar;

import java.util.List;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.message.OutputMessage;
import racingcar.parse.Parse;
import racingcar.validation.CarValidator;
import racingcar.validation.InputValidator;

public class AppController {

    public void run() {
        Output.print(OutputMessage.INPUT_GUIDE_CAR_NAME.getMessage());
        String carNamesInput = Input.readLine();
        InputValidator.notEmpty(carNamesInput);

        List<String> tokens = Parse.splitByDelimiter(carNamesInput);
        CarValidator.carNameFormat(tokens);
    }

}
