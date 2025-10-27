package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputParser {

    public static List<String> parseListByDelimiter(final String input, final String delimiterRegx) {
        return Arrays.stream(input.split(delimiterRegx)).collect(Collectors.toList());
    }

    public static int parseInt(final String input) {
        try {
            return Integer.parseInt(input);

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닙니다." + input);
        }
    }
}
