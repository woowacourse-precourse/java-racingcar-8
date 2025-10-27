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
        int count = parseRoundCountRequest(roundCount);
        validatePositive(count);
        return count;
    }

    private static int parseRoundCountRequest (String roundCount) {
        try{
            return Integer.parseInt(roundCount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도회수로 적합하지 않은 문자가 있습니다.");
        }
    }

    private static void validatePositive(int roundCount) {
        if(roundCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
