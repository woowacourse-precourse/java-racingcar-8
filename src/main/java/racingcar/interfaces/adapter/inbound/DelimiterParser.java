package racingcar.interfaces.adapter.inbound;

import java.util.Arrays;
import java.util.List;

public class DelimiterParser {
    private final String CAR_NAME_DELIMITER = ",";

    public List<String> splitToList(String data) {
        return Arrays.stream(data.split(CAR_NAME_DELIMITER))
                .map(String::trim)
                .toList();
    }

}
