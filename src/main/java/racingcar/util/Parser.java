package racingcar.util;

import java.util.Arrays;
import java.util.List;
import racingcar.util.CarNameValidator;

public class Parser {
    private static final String DELIMITERS = ",";

    private Parser() {}

    public static List<String> parseInput(String rawInput) {
        String[] names = rawInput.split(DELIMITERS, -1);
        for (String name : names) {
            CarNameValidator.validateCarName(name.trim());
        }
        return List.of(names);
    }
}
