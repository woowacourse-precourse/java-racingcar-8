package racingcar.view;

import racingcar.Messages;


public class ConsoleOutput{


    public static void printCarDistance(String carStatus) {
        System.out.println(carStatus);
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

