package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    private static final String DELIMITER = ",";

    public static List<String> parseCarNames(String input) {
        String[] carNames = splitWithComma(input);
        return toTrimmedList(carNames);
    }

    private static String[] splitWithComma(String string) {
        return string.split(DELIMITER,-1);
    }

    private static List<String> toTrimmedList(String[] strings) {
        List<String> trimmedList = new ArrayList<>();
        for (String string : strings) {
            trimmedList.add(string.trim());
        }
        return trimmedList;
    }
}
