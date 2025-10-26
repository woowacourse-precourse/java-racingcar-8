package racingcar.adaptor;

import static java.lang.String.format;
import static java.lang.String.join;
import static java.lang.System.out;

import java.util.ArrayList;
import java.util.List;
import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Cars;
import racingcar.hexagon.domain.Distance;
import racingcar.hexagon.domain.Race;
import racingcar.hexagon.outbound.RaceBroadcaster;

public class ApplicationOutputWriter implements RaceBroadcaster {

    private static final String STRAT_MESSAGE = "\n실행결과";

    private static final String SCORE_FORMAT = "%s : %s";
    private static final String DISTANCE_MARKER = "-";

    private static final String WINNER_FORMAT = "최종 우승자 : %s";
    private static final String WINNER_DELIMITER = ", ";

    @Override
    public void announceStart() {
        out.println(STRAT_MESSAGE);
    }

    @Override
    public void relayScore(Race race) {
        Cars cars = race.getCars();

        for (Car car : cars) {
            String indication = getScoreIndication(car);
            out.println(indication);
        }

        out.println();
    }

    @Override
    public void announceResult(Race race) {
        Cars cars = race.getCars();

        List<String> winnerName = getWinnerName(cars);
        String formatted = format(WINNER_FORMAT, join(WINNER_DELIMITER, winnerName));

        out.println(formatted);
    }

    private String getScoreIndication(Car car) {
        String name = getLiteralName(car);
        String renderedDistance = renderScore(car.getDistance());

        return format(SCORE_FORMAT, name, renderedDistance);
    }

    private String renderScore(Distance distance) {
        StringBuilder stringBuilder = new StringBuilder();

        long remaining = distance.value();
        while (remaining-- > 0) {
            stringBuilder.append(DISTANCE_MARKER);
        }

        return stringBuilder.toString();
    }

    private List<String> getWinnerName(Cars cars) {
        Cars winners = cars.getMaxDistance();

        List<String> winnerName = new ArrayList<>();

        for (Car car : winners) {
            String name = getLiteralName(car);
            winnerName.add(name);
        }

        return winnerName;
    }

    private String getLiteralName(Car car) {
        return car.getName()
                .value();
    }
}
