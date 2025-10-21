package racingcar.io.input;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    public static final String DELIMITER = ",";

    private InputParser() {}

    public static List<String> parseNames(String raw) {
        return Arrays.stream(raw.split(DELIMITER))
                .map(String::trim)
                .toList();
    }
}
