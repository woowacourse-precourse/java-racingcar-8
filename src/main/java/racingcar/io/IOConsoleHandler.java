package racingcar.io;

import static racingcar.io.Message.REQUEST_CAR_NAMES_MESSAGE;
import static racingcar.io.Message.REQUEST_TRY_COUNT_MESSAGE;

import camp.nextstep.edu.missionutils.Console;

public class IOConsoleHandler implements IOHandler {

    public String getCarNames(){
        System.out.println(REQUEST_CAR_NAMES_MESSAGE.getDisplayText());
        return Console.readLine();
    }

    public String getTryCount(){
        System.out.println(REQUEST_TRY_COUNT_MESSAGE.getDisplayText());
        return Console.readLine();
    }
}
