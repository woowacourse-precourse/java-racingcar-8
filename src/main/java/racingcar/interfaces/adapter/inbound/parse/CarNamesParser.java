package racingcar.interfaces.adapter.inbound.parse;

import racingcar.domain.car.Name;

import java.util.Arrays;
import java.util.List;

public class CarNamesParser implements Parser<List<Name>> {
    private final String CAR_NAME_DELIMITER = ",";

    @Override
    public List<Name> parse(String data) {
        return Arrays.stream(data.split(CAR_NAME_DELIMITER))
                .map(String::trim)
                .map(Name::new)
                .toList();
    }
}
