package racingcar.view;


import racingcar.Messages;

public class PrintUtil {

    private static final String MOVE = "-";

    public static String moveDistance(int distance) {
        return MOVE.repeat(distance);
    }

    public static void printCarDistance(String name, int distance) {
        System.out.println(name + " : " + PrintUtil.moveDistance(distance));
    }

    public static void printResultTitle() {
        System.out.println(Messages.RESULT_TITLE);
    }

}
