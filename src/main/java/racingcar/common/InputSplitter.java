package racingcar.common;

import java.util.Arrays;
import java.util.List;

public class InputSplitter {

    private static final String DEFAULT_DELIMITER = ",";

    public static List<String> split(final String input) {
        return Arrays.stream(input.split(DEFAULT_DELIMITER, -1))
                .map(String::trim)
                .toList();
    }
}
