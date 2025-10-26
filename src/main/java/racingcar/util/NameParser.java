package racingcar.util;

import java.util.Arrays;
import java.util.List;

public class NameParser {
    private static final String DELIMITER = ",";

    private NameParser() {
    }

    public static List<String> parseCommaSeparated(final String raw) {
        return Arrays.stream(raw.split(DELIMITER))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }
}
