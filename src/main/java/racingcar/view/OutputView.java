package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.RaceWinners;

public class OutputView {
    private static final String RACING_PROGRESS_MESSAGE = "\n실행 결과";
    private static final String MOVE_SYMBOL = "-";
    private static final String COLON = " : ";
    private static final String COMMA = ", ";
    private static final String WINNERS_MESSAGE = "최종 우승자" + COLON;

    public static void printRacingResult() {
        System.out.println(RACING_PROGRESS_MESSAGE);
    }

    public static void printRacingProgress(Cars cars) {
        for (Car car : cars.getCars()) {
            System.out.println(car.getCarName() + COLON + MOVE_SYMBOL.repeat(car.getPosition()));
        }
        System.out.println();
    }

    public static void printWinners(RaceWinners raceWinners) {
        System.out.println(WINNERS_MESSAGE + String.join(COMMA, raceWinners.getWinnersNames()));
    }
}
