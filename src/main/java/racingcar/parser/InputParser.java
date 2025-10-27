package racingcar.parser;

import java.util.Arrays;

public class InputParser {
    private static final String DELIMITER = ",";

    public String[] parseCarNames(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .toArray(String[]::new);
    }
}
