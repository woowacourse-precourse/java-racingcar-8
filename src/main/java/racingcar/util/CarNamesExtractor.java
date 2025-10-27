package racingcar.util;

import java.util.Arrays;
import java.util.List;

public class CarNamesExtractor {
    public static List<String> extractCarNames(String carNames) {
        carNames = carNames.replace(" ", "");
        String[] names = carNames.split(",");
        return Arrays.asList(names);
    }
}
