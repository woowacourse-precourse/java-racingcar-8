package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String CAR_NAMES_DELIMITER = ",";

    private InputView() {
    }

    public static String readCarNames() {
        return Console.readLine();
    }

    public static String readTryCount() {
        return Console.readLine();
    }
}
