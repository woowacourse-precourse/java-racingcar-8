package racingcar.util;

import static java.util.Arrays.stream;

import java.util.List;

/**
 * CarNameParser 클래스는 자동차 이름을 파싱하는 기능을 제공합니다.
 */
public class CarNameParser {

    public List<String> parse(String input) {
        String[] names = input.split(",", -1);
        names = stream(names)
                .map(String::trim)
                .toArray(String[]::new);
        return List.of(names);
    }
}
