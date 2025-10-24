package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NameParser {
    public static List<String> parse(String input){

        return Arrays.stream(input.split(","))
                .collect(Collectors.toList());
    }
}
