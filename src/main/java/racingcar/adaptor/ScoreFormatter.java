package racingcar.adaptor;

import static java.lang.String.format;

import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Distance;

public class ScoreFormatter {
    private static final String SCORE_FORMAT = "%s : %s";
    private static final String DISTANCE_MARKER = "-";

    public String getScoreFormat(Car car) {
        String name = getLiteralName(car);
        String renderedDistance = renderScore(car.distance());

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

    private String getLiteralName(Car car) {
        return car.name()
                .value();
    }
}
