package racingcar.parser;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    // todo 구분자는 ,뿐이다 그럼 이름에 특수 기호가 들어가도 상관 없는가?
    public static List<String> parseInput(String input) {
        return Arrays.stream(input.trim().split(",")).toList();
    }
}
