package racingcar;

import java.util.List;
import java.util.regex.Pattern;

public record CarNamesRequest(
        List<String> carNames
) {
    private static final String DELIMITER = ",";

    public static CarNamesRequest of(final String input) {
        final List<String> names =  Pattern.compile(DELIMITER)
                .splitAsStream(input)
                .map(String::trim)
                .toList();

        return new CarNamesRequest(names);
    }
}
