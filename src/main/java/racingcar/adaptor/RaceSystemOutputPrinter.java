package racingcar.adaptor;

import static java.lang.String.join;
import static java.lang.System.out;

import java.util.ArrayList;
import java.util.List;
import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Cars;
import racingcar.hexagon.domain.Distance;
import racingcar.hexagon.domain.Race;
import racingcar.hexagon.outbound.RaceBroadcaster;

public class RaceSystemOutputPrinter implements RaceBroadcaster {

    @Override
    public void publishStart(Race race) {
        printStart();
    }

    @Override
    public void relayScores(Race race) {
        printScores(race.getCars());
    }

    @Override
    public void announceWinner(Race race) {
        printWinner(race.getWinners());
    }

    private void printStart() {
        out.println("\n실행결과");
    }

    private void printScores(Cars cars) {
        for (Car car : cars) {
            String name = getLiteralName(car);
            String renderedDistance = renderScore(car.getDistance());

            out.printf("%s : %s%n", name, renderedDistance);
        }
        out.println();
    }

    private String renderScore(Distance distance) {
        StringBuilder stringBuilder = new StringBuilder();

        long remaining = distance.value();
        while (remaining-- > 0) {
            stringBuilder.append("-");
        }

        return stringBuilder.toString();
    }

    private void printWinner(Cars cars) {
        List<String> winnerName = new ArrayList<>();

        for (Car car : cars) {
            winnerName.add(getLiteralName(car));
        }

        out.printf("최종 우승자 : %s%n", join(", ", winnerName));
    }

    private String getLiteralName(Car car) {
        return car.getName()
                .value();
    }
}
