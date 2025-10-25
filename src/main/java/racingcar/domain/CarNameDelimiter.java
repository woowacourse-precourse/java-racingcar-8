package racingcar.domain;

import java.util.Arrays;
import java.util.List;

public class CarNameDelimiter {

    private static final String DELIMITER = ",";
    private static final String DELIMITER_NAME = "쉼표";

    @Override
    public String toString() {
        return "%s(%s)".formatted(DELIMITER, DELIMITER_NAME);
    }

    public List<String> parseCarNames(String names) {
        return Arrays.stream(names.split(DELIMITER)).toList();
    }
}
