package racingcar.io;

import static racingcar.io.Message.REQUEST_CAR_NAMES_MESSAGE;
import static racingcar.io.Message.REQUEST_TRY_COUNT_MESSAGE;

import camp.nextstep.edu.missionutils.Console;
import java.io.IOException;

public class IOConsoleHandler implements IOHandler {

    public String getCarNames(){
        System.out.println(REQUEST_CAR_NAMES_MESSAGE.getDisplayText());
        return Console.readLine();
    }

    public int getTryCount(){
        try {
            System.out.println(REQUEST_TRY_COUNT_MESSAGE.getDisplayText());
            int tryCount = Integer.parseInt(Console.readLine());
            if(tryCount <= 0){
                throw new IllegalArgumentException("invalid try count");
            }
            return tryCount;
        }catch (Exception e){
            throw new IllegalArgumentException("invalid try count");
        }
    }
}
