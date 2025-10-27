package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public static String getCarNames() {
        System.out.println(ViewMessages.CAR_NAMES_INPUT);
        return Console.readLine();
    }

    public static String getAttempts() {
        System.out.println(ViewMessages.ATTEMPTS_INPUT);
        return Console.readLine();
    }
}
