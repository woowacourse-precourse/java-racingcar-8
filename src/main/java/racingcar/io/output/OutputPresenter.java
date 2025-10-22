package racingcar.io.output;

import java.util.List;
import java.util.Map;

public class OutputPresenter {

    private static final String HEADER = "\n실행 결과";
    private static final String CAR_POSITION_SEPARATOR = " : ";
    private static final String POSITION_MARK = "-";
    private static final String NEWLINE = "\n";
    private static final String WINNER = "최종 우승자 : ";
    private static final String DELIMITER = ", ";

    private OutputPresenter() {}

    public static String header() {
        return HEADER;
    }

    public static String round(Map<String, Integer> state) {
        StringBuilder sb = new StringBuilder();
        state.forEach((name, pos) -> {
            sb.append(name)
                    .append(
                            CAR_POSITION_SEPARATOR)
                    .append(POSITION_MARK.repeat(Math.max(0, pos)))
                    .append(NEWLINE);
        });
        return sb.toString();
    }

    public static String winners(List<String> names) {
        return WINNER + String.join(DELIMITER, names);
    }
}
