package racingcar.view;


import racingcar.Messages;

public class PrintUtil {

    private static final String MOVE = "-";

    public static void moveDistance(int distance) {
        System.out.println(MOVE.repeat(distance));
    }

    public static void printResultTitle() {
        System.out.println(Messages.RESULT_TITLE);
    }

}
