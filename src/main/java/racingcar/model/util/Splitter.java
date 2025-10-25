package racingcar.model.util;

import java.util.Arrays;
import java.util.List;

public final class Splitter {
    public static final String DELIMITER = ",";

    private Splitter() {
    }

    public static List<String> split(final String value) {
        return Arrays.stream(value.split(DELIMITER))
                .filter(s -> !s.isEmpty())
                .map(String::trim)
                .toList();
    }
}
