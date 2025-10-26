package racingcar.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputParser {

    public static final String DELIMITER_COMMA = ",";

    private InputParser() {
    }

    public static List<String> parseSplitNames(String input) {
        return Arrays.stream(input.split(DELIMITER_COMMA))
                .map(String::trim)
                .toList();
    }

    public static int parseToPositiveInt(String input) {
        try {
            return validatePositiveNumber(Integer.parseInt(input));
        } catch(NumberFormatException exception) {
            throw new IllegalArgumentException();
        }
    }

    private static int validatePositiveNumber(int input) {
        if (input < 0) {
            throw new IllegalArgumentException();
        }
        return input;
    }
}
