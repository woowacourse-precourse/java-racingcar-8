package racingcar.util;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    private static final String DELIMITERS = ",";

    private Parser() {}

    public static List<String> parseInput(String rawInput) {
        String[] names = rawInput.split(DELIMITERS, -1);

        List<String> trimmedAndValidateNames = new ArrayList<>();

        for (String name : names) {
            String trimmedName = name.trim();
            Validator.validateCarName(trimmedName);
            trimmedAndValidateNames.add(trimmedName);
        }
        return List.copyOf(trimmedAndValidateNames);
    }
}
