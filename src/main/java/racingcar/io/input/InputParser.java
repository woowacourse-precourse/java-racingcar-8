package racingcar.io.input;

import static racingcar.exception.ExceptionMessage.INPUT_NAME_IS_EMPTY;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    public static final String DELIMITER = ",";

    private InputParser() {
    }

    public static List<String> parseNames(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException(INPUT_NAME_IS_EMPTY);
        }
        return Arrays.stream(raw.split(DELIMITER))
                .map(String::trim)
                .toList();
    }
}
