package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

public class OutputView {
    private static final String RESULT_HEADER = "\n실행 결과";
    private static final String WINNER_PREFIX = "최종 우승자 : ";
    private static final String POSITION_MARKER = "-";
    private static final String NAME_POSITION_SEPARATOR = " : ";
    private static final String WINNER_DELIMITER = ", ";

    public void printResultHeader() {
        System.out.println(RESULT_HEADER);
    }

    public void printRoundResult(Cars cars) {
        cars.getCars().forEach(this::printCarPosition);  // forEach로 더 간결하게
        System.out.println();
    }

    private void printCarPosition(Car car) {
        System.out.println(car.getName() + NAME_POSITION_SEPARATOR + createPositionMarker(car.getPosition()));
    }

    private String createPositionMarker(int position) {
        return POSITION_MARKER.repeat(position);
    }

    public void printWinners(List<String> winners) {
        String winnerNames = String.join(WINNER_DELIMITER, winners);
        System.out.println(WINNER_PREFIX + winnerNames);
    }
}