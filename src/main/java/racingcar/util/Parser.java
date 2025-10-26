package racingcar.util;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    private static final String DELIMITER = ",";

    private Parser() {
    }

    public static List<String> parseCarNames(String input) {
        String[] carNames = input.split(DELIMITER, -1);  // -1: 후미에 비어있는 문자열까지 처리
        return toTrimmedList(carNames);
    }

    private static List<String> toTrimmedList(String[] strings) {
        List<String> trimmedList = new ArrayList<>();
        for (String string : strings) {
            trimmedList.add(string.trim());
        }
        return trimmedList;
    }
}
