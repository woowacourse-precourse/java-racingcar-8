package racingcar.adaptor;

import static java.lang.String.format;
import static java.lang.String.join;

import java.util.ArrayList;
import java.util.List;
import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Cars;
import racingcar.hexagon.domain.Name;

public class WinnerFormatter {
    private static final String WINNER_FORMAT = "최종 우승자 : %s";
    private static final String WINNER_DELIMITER = ", ";

    public String getWinnerFormat(Cars winners) {
        List<String> winnerName = new ArrayList<>();

        for (Car car : winners) {
            Name carName = car.name();
            String literalName = carName.value();
            winnerName.add(literalName);
        }

        String joinedNames = join(WINNER_DELIMITER, winnerName);
        return format(WINNER_FORMAT, joinedNames);
    }

}
