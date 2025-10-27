package racingcar.domain.car.parser;

import racingcar.domain.car.CarName;

import java.util.Arrays;
import java.util.List;

public class CarNameParser implements Parser<CarName> {
    private static final String DELIMITER = ",";

    @Override
    public List<CarName> parse(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(CarName::new)
                .toList();
    }
}

