package racingcar.domain;

import java.util.Arrays;
import java.util.List;

public class CarNameDelimiter {

    private final String delimiter;
    private final String delimiterName;

    public CarNameDelimiter(String delimiter, String delimiterName) {
        this.delimiter = delimiter;
        this.delimiterName = delimiterName;
    }

    @Override
    public String toString() {
        return "%s(%s)".formatted(delimiter, delimiterName);
    }

    public List<String> parseName(String names) {
        return Arrays.stream(names.split(delimiter)).toList();
    }
}
