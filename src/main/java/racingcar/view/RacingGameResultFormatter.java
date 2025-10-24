package racingcar.view;

import racingcar.domain.Delimiter;
import racingcar.domain.Car;
import java.util.List;

public class RacingGameResultFormatter {

    private final Delimiter delimiter;

    public RacingGameResultFormatter(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    public String formatStep(List<Car> cars) {
        StringBuilder sb = new StringBuilder();
        sb.append(System.lineSeparator());
        for (Car car : cars) {
            sb.append(car.getName())
                    .append(" : ")
                    .append("-".repeat(car.getDistance()))
                    .append(System.lineSeparator());
        }
        return sb.toString();
    }

    public String formatWinners(List<Car> winners) {
        StringBuilder sb = new StringBuilder();
        sb.append("최종 우승자 : ");

        for (int i = 0; i < winners.size(); i++) {
            sb.append(winners.get(i).getName());

            if (i < winners.size() - 1) {
                sb.append(delimiter.getValue());
            }
        }

        return sb.toString();
    }
}
