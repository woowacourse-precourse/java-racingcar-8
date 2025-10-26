package racingcar.client.converter;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.dto.RacingCars;
import racingcar.entity.RacingCar;

public class StringToRacingCarsConverter implements Converter<RacingCars, String> {

    private final static String NAME_DELIMITER = ",";

    @Override
    public RacingCars convert(String source) {
        List<String> racingCarNames = Arrays.stream(source.split(NAME_DELIMITER))
            .map(String::trim)
            .toList();
        validDuplicatedName(racingCarNames);

        return RacingCars.create(racingCarNames.stream()
            .map(RacingCar::create)
            .toList());
    }

    private void validDuplicatedName(List<String> racingCarNames) {
        Set<String> distinctNames = new HashSet<>(racingCarNames);
        if(distinctNames.size() != racingCarNames.size()) {
            throw new IllegalArgumentException("duplicated name in racingCars");
        }
    }
}
