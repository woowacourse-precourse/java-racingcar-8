package racingcar.view;


public class PrintUtil {

    private static final String MOVE = "-";

    public static String moveDistance(int distance) {
        return MOVE.repeat(distance);
    }
}
