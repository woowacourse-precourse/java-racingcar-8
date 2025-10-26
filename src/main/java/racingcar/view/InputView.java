package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import static racingcar.domain.ViewMessage.CAR_NAME_INPUT_INFO;
import static racingcar.domain.ViewMessage.TRY_COUNT_INPUT_INFO;

public class InputView {

    public String getCarNameInput() {
        System.out.println(CAR_NAME_INPUT_INFO);
        return Console.readLine();
    }

    public String getTryCountInput() {
        System.out.println(TRY_COUNT_INPUT_INFO);
        return Console.readLine();
    }

}
