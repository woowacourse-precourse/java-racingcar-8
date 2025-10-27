package racingcar.service.util;

import java.util.Arrays;
import java.util.List;

public class Parser {
    public static List<String> splitByComma(String input) {
        return Arrays.asList(input.split(","));
    }
}