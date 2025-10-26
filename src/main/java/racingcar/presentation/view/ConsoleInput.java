package racingcar.presentation.view;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInput {

    public static String readCarNames() {
        return Console.readLine();
    }

    public static int readAttempt() {
        return Integer.parseInt(Console.readLine());
    }
}

