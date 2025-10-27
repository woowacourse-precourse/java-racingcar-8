package racingcar.util;

import java.util.Arrays;
import java.util.List;

public class StringUtils {
    private StringUtils() {
    }

    public static List<String> splitByComma(String input) {
        return Arrays.asList(
                input.replaceAll("\\s+", "")
                        .split(",")
        );
    }
}
