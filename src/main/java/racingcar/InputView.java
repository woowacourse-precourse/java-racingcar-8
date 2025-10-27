package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class InputView {
    public String readCarNames() {
        System.out.println(Message.CARNAMES_HEADER.getMessage());
        return readLine();
    }

    public String readAttemptCount() {
        System.out.println(Message.ATTEMPT_COUNT_HEADER.getMessage());
        return readLine();
    }
}
