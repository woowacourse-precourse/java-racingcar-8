package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import static racingcar.view.ViewMessage.CAR_NAME_INPUT_INFO;
import static racingcar.view.ViewMessage.TRY_COUNT_INPUT_INFO;

public class InputView {

    public String getCarNameInput() {
        System.out.println(CAR_NAME_INPUT_INFO.getMessage());
        return Console.readLine();
    }

    public String getTryCountInput() {
        System.out.println(TRY_COUNT_INPUT_INFO.getMessage());
        return Console.readLine();
    }

}
