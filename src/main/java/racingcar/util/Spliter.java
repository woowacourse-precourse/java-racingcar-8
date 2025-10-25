package racingcar.util;

import java.util.Arrays;
import java.util.List;

public class Spliter {

    public List<String> splitCarNames(String carNames) {
        return Arrays.stream(carNames.split(",")).toList();
    }
}
