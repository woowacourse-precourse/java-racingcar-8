package racingcar.interfaces.adapter.inbound.parse;

import java.util.Arrays;
import java.util.List;

public class CarNamesParser implements Parser<List<String>> {
    private final String CAR_NAME_DELIMITER = ",";

    @Override
    public List<String> parse(String data) {
        return Arrays.stream(data.split(CAR_NAME_DELIMITER))
                .map(String::trim)
                .toList();
    }
}
