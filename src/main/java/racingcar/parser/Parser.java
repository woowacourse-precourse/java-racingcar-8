package racingcar.parser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Parser {
    public static List<String> parse(String input) {
        List<String> carNames = Arrays.stream(input.split(",", -1)).toList();
        return carNames;
    }

    public static Integer parsedRoundCountRequest (String roundCount) {
        try{
            int count = Integer.parseInt(roundCount);
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도횟수로 적합하지 않은 문자가 있습니다");
        }
    }
}
