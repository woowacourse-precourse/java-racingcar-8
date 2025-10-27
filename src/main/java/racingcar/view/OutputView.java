package racingcar.view;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.model.Car;
import racingcar.model.RaceHistory;

public class OutputView {

    private static final String EXECUTION_RESULT = "\n실행결과";

    public void printRacingGameResult(RaceHistory raceHistory, List<Car> winners) {
        System.out.println(EXECUTION_RESULT);
        printRaceHistory(raceHistory);
    }

    private void printRaceHistory(RaceHistory raceHistory) {
        for (List<Car> turn : raceHistory.getRaceHistory()) {
            turn.forEach(this::printCarStatus);
            System.out.println();
        }
    }

    private void printCarStatus(Car car) {
        System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
    }
}
