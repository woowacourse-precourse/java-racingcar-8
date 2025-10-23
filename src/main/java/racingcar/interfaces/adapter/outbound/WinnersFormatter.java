package racingcar.interfaces.adapter.outbound;

import java.util.List;

public class WinnersFormatter {
    private static final String WINNERS_DELIMITER = ", ";

    public String format(List<String> winners) {
        return String.join(WINNERS_DELIMITER, winners);
    }
}
