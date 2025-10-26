package racingcar.util;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class CarNamesInputHandler {

    public List<String> readCarNames() {

        String input = Console.readLine();

        return splitCarNames(input);

    }

    public List<String> splitCarNames(String input) {

        // split(",")으로 자동차의 이름을 분리하고 trim()으로 공백을 제거
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();
    }
}
