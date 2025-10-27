package racingcar.util;

import java.util.Arrays;
import java.util.List;

public class StringUtils {
    private StringUtils() {}

    public static List<String> splitbyComma(String input) {
        return Arrays.asList(
                input.split(",")
        );
    }
}
