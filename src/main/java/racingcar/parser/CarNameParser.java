package racingcar.parser;

import java.util.Arrays;
import java.util.List;

public class CarNameParser {

    private static final String delimiter = ",";

    private CarNameParser() {}

    public static List<String> parse(String input) {
        String[] carNames = input.split(delimiter, -1);
        return Arrays.stream(carNames)
                .toList();
    }
}
