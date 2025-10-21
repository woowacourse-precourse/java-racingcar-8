package racingcar.parser;

import java.util.Arrays;
import java.util.List;

public class CarNameParser {

    private CarNameParser() {}

    public static List<String> parse(String carNames) {
        String[] tokens = carNames.split(",");
        return Arrays.stream(tokens)
                .toList();
    }
}
