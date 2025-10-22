package racingcar.parser;

import java.util.Arrays;
import java.util.List;

public class CarNameParser {
    private static final String DELIMITER = ",";

    private CarNameParser() {}

    public static List<String> parse(String carNames) {
        return Arrays.stream(carNames.split(DELIMITER)).map(String::trim).toList();
    }
}
