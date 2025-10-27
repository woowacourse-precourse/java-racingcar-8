package racingcar.model;

import java.util.Arrays;
import java.util.List;

public class Splitter {
    private static String DELIMITER = ",";

    public List<String> carNames(String carNames) {
        return Arrays.stream(carNames.split(DELIMITER))
                .map(String::trim)
                .toList();
    }
}
