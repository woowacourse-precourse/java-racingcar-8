package racingcar.utils;

import java.util.Arrays;
import java.util.List;

public class StringUtils {

    private static final String DEFAULT_SEPARATOR = ",";

    private StringUtils() {
    }

    public static List<String> split(String input) {
        return split(input, DEFAULT_SEPARATOR);
    }

    public static List<String> split(String input, String separator) {
        return toList(input.split(separator));
    }

    private static List<String> toList(String[] values) {
        return Arrays.asList(values);
    }
}
