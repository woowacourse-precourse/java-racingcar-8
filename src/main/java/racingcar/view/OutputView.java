package racingcar.view;

import java.util.stream.Collectors;
import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.model.RaceHistory;

public class OutputView {

    private static final String EXECUTION_RESULT = "\n실행결과";
    private static final String FINAL_WINNER = "최종 우승자 : ";

    public void printRacingGameResult(RaceHistory raceHistory, Cars winners) {
        System.out.println(EXECUTION_RESULT);
        printRaceHistory(raceHistory);
        printRacingGameWinner(winners);
    }

    private void printRaceHistory(RaceHistory raceHistory) {
        raceHistory.getRaceHistory().forEach(turn -> {
            turn.getCars().forEach(this::printCarStatus);
            System.out.println();
        });
    }

    private void printCarStatus(Car car) {
        System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
    }

    private void printRacingGameWinner(Cars winners) {
        String result = winners.getCars()
                .stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
        System.out.println(FINAL_WINNER + result);
    }
}
