package racingcar.parse;

import java.util.List;

public class Parse {

    private final static String DELIMITER = ",";

    public static List<String> splitByDelimiter(String input) {
        return List.of(input.split(DELIMITER));
    }
}
