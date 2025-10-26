package racingcar;

import java.util.List;

public class OutputView {
    private static final String RESULT_HEADER = "\n실행 결과";
    private static final String POSITION_MARKER = "-";
    private static final String NAME_POSITION_SEPARATOR = " : ";
    private static final String WINNER_PREFIX = "최종 우승자 : ";
    private static final String WINNER_DELIMITER = ", ";

    public void printResultHeader() {
        System.out.println(RESULT_HEADER);
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            printCarStatus(car);
        }
        System.out.println();
    }

    private void printCarStatus(Car car) {
        String positionMarkers = POSITION_MARKER.repeat(car.getPosition());
        System.out.println(car.getName() + NAME_POSITION_SEPARATOR + positionMarkers);
    }

    public void printWinners(List<String> winners) {
        String winnersString = String.join(WINNER_DELIMITER, winners);
        System.out.println(WINNER_PREFIX + winnersString);
    }
}