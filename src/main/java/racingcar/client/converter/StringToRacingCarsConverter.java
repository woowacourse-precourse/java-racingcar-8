package racingcar.client.converter;

import java.util.Arrays;
import racingcar.dto.RacingCars;
import racingcar.entity.RacingCar;

public class StringToRacingCarsConverter implements Converter<RacingCars, String> {

    private final static String NAME_DELIMITER = ",";

    @Override
    public RacingCars convert(String source) {
        return RacingCars.create(Arrays.stream(source.split(NAME_DELIMITER))
            .map(String::trim)
            .map(RacingCar::create)
            .toList());
    }
}
