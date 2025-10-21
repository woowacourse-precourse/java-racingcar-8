package racingcar.io.output;

import java.util.Map;

public class OutputPresenter {

    public static final String HEADER = "실행 결과\n";
    private static final String CAR_POSITION_SEPARATOR = " : ";
    private static final String POSITION_MARK = "-";
    private static final String NEWLINE = "\n";

    private OutputPresenter() {}

    public static String header() {
        return HEADER;
    }

    public static String round(Map<String, Integer> state) {
        StringBuilder sb = new StringBuilder();
        state.forEach((name, pos) -> {
            sb.append(name)
                    .append(CAR_POSITION_SEPARATOR)
                    .append(POSITION_MARK.repeat(Math.max(0, pos)))
                    .append(NEWLINE);
        });
        return sb.toString();
    }
}
