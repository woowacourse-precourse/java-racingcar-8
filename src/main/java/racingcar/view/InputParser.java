package racingcar.view;

import racingcar.util.Validations;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class InputParser {

    private InputParser() {}

    public static List<String> parseNames(String input) {
        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        Validations.validateNames(names);
        return names;
    }

    public static int parseAttempts(String input) {
        int attempts = Integer.parseInt(input.trim());
        Validations.validateAttempts(attempts);
        return attempts;
    }
}
