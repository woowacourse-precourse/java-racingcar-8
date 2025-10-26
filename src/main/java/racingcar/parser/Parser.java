package racingcar.parser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Parser {
    public static List<String> parse(String input) {
        List<String> carNames = Arrays.stream(input.split(",", -1)).toList();
        return carNames;
    }


}
