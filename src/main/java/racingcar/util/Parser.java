package racingcar.util;

import java.util.Arrays;
import java.util.List;

public class Parser {
    private static final String CAR_NAMES_DELIMITER = ",";

    private Parser() {
    }

    public static List<String> parseCarNames(String input) {
        return Arrays.stream(input.split(CAR_NAMES_DELIMITER))
                .map(String::trim) // 이름 앞뒤 공백 제거
                .toList();
    }

    public static int parseTryCount(String tryCountInput) {
        return Integer.parseInt(tryCountInput);
    }
}
