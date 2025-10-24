package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CarNameManager {
    public static List<String> parse(String input){

        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("빈 문자열입니다.");
        }

        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        if (names.stream().allMatch(String::isEmpty)) {
            throw new IllegalArgumentException("쉼표(,)만 입력되었습니다.");
        }

        if (names.stream().anyMatch(String::isEmpty)) {
            throw new IllegalArgumentException("비어있는 이름이 있습니다.");
        }

        return names;
    }
}
