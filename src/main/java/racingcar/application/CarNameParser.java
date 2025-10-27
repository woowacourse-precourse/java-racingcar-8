package racingcar.application;

import java.util.Arrays;
import java.util.List;

public class CarNameParser {

    private static final String DELIMITER = ",";

    public List<String> parse(String rawUserInput) {
        return Arrays.stream(rawUserInput.split(DELIMITER))
                .map(String::trim)
                .toList();
    }
}
