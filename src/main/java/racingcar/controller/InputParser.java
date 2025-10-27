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
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력가능합니다.");
        }
    }
}
