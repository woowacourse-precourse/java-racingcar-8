package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputParser {
    //입력값을 ,로 나누는 메서드
    public static List<String> parseInput(String input) {
        return Arrays.stream(input.split(","))
                .collect(Collectors.toList());
    }
}
