package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.Constants;

public class InputView {
    public String readNameInput(){
        System.out.println(Constants.NAME_INPUT_MESSAGE.get());
        return Console.readLine();
    }
}
