package racingcar.domain.util;

import java.util.Arrays;
import java.util.List;
import racingcar.domain.CarName;
import racingcar.domain.CarNames;

public class Parser {
    public CarNames parseName(String inputString) {
        List<CarName> names = Arrays.stream(inputString.split(","))
                .map(name -> CarName.from(name.trim()))
                .toList();
        return CarNames.of(names);
    }
}
