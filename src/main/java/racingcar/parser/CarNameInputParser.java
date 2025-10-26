package racingcar.parser;

import java.util.Arrays;
import java.util.List;

public class CarNameInputParser {

    public static List<String> defaultParser(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();
    }
}
