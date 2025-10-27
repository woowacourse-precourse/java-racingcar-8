package racingcar.parser;

import java.util.Arrays;

public class Parser {

    private static final String DELIMITER = ",";

    public static String[] parseCarNames(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .toArray(String[]::new);
    }
}