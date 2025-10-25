package racingcar.util;

import java.util.List;

public class CarNameParser {

    public static List<String> parseCarNames(String carNamesText) {
        return List.of(carNamesText.split(",", -1));
    }
}
