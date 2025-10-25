package racingcar.util;


import racingcar.Messages;

public class PrintUtil {

    private static final String MOVE = "-";

    public static String moveDistance(int distance) {
        return MOVE.repeat(distance);
    }

    public static String makeCarDistance(String name, int distance) {
        return name + " : " + PrintUtil.moveDistance(distance);
    }

    public static String printResultTitle() {
        return Messages.RESULT_TITLE;
    }

}
