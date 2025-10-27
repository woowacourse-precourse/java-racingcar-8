package racingcar.controller;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    public List<String> parseCarNames(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();
    }

    public int parsePlayCount(String input) {
        return Integer.parseInt(input.trim());
    }
}
