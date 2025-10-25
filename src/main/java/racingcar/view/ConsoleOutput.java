package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.Messages;
import racingcar.util.PrintUtil;

public class ConsoleOutput{


    public static void printCarDistance(String name, int distance) {
        System.out.println(PrintUtil.makeCarDistance(name, distance));
    }


    public static void printNameInputPrompt() {
        System.out.println(Messages.PROMPT_NAMES);
    }

    public static void printAttemp() {
        System.out.println(Messages.ATTEMPTS);
    }

    public static void printResultMessage() {
        System.out.println(Messages.RESULT_TITLE);
    }

}

