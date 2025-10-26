package racingcar.util;

import java.util.Arrays;
import java.util.List;

public class Parser {

    private static final String DELIMITER = ",";

    public List<String> parseCarNames(String inputCarNames) {
        return Arrays.stream(inputCarNames.split(DELIMITER))
                .map(String::trim)
                .toList();
    }

    public int parseCount(String count) {
        return Integer.parseInt(count);
    }
}
