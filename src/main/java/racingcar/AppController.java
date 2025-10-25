package racingcar;

import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.message.OutputMessage;

public class AppController {

    public void run() {
        Output.print(OutputMessage.INPUT_GUIDE_CAR_NAME.getMessage());
        String carNamesInput = Input.readLine();
    }

}
