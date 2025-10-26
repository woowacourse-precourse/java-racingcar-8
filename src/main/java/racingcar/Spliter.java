package racingcar;

import java.util.List;

public class Spliter {

    public static List<String> splitDot(String input) {
        return List.of(input.split(","));
    }
}
