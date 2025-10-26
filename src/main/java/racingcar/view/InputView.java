package racingcar.view;

import static racingcar.view.Message.REQUEST_CAR_NAMES;
import static racingcar.view.Message.REQUEST_ROUND_COUNT;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static void printMessage(Message message) {
        System.out.println(message);
    }

    public static String requestCarNames() {
        printMessage(REQUEST_CAR_NAMES);
        return Console.readLine();
    }

    public static String requestRoundCount() {
        printMessage(REQUEST_ROUND_COUNT);
        return Console.readLine();
    }
}
