package racingcar.util;

import java.util.Arrays;
import java.util.List;

public final class CarNameParser {

    private static final String DELIMITER = ",";
    private static final String DELIMITER_NAME = "쉼표";
    private static final String DELIMITER_NAME_FORMAT = "%s(%s)";

    // 인스턴스화 방지
    private CarNameParser() {
    }

    public static String delimiterName() {
        return DELIMITER_NAME_FORMAT.formatted(DELIMITER, DELIMITER_NAME);
    }

    public static List<String> parseCarNames(String names) {
        return Arrays.stream(names.split(DELIMITER)).toList();
    }
}
