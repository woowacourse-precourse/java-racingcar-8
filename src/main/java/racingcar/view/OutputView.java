package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    private static final String MSG_EXECUTION_HEADER = "\n실행 결과";
    private static final String POSITION_MARKER = "-";
    private static final String NAME_POSITION_SEPARATOR = " : ";
    private static final String MSG_FINAL_WINNER_PREFIX = "최종 우승자 : ";
    private static final String WINNER_DELIMITER = ", ";

    public void printExecutionResultHeader() {
        System.out.println(MSG_EXECUTION_HEADER);
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String positionString = POSITION_MARKER.repeat(car.getPosition());
            System.out.println(car.getDriverName() + NAME_POSITION_SEPARATOR + positionString);
        }
        System.out.println();
    }

    public void printWinners(List<String> winnerNames) {
        String joinedNames = String.join(WINNER_DELIMITER, winnerNames);
        System.out.println(MSG_FINAL_WINNER_PREFIX + joinedNames);
    }
}