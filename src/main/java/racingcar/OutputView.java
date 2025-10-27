package racingcar;

import java.util.List;

public class OutputView {
    private static final String RESULT_START_MESSAGE = "\n실행 결과";
    private static final String POSITION_MARK = "-";
    private static final String NAME_SEPARATOR = " : ";
    private static final String WINNER_MESSAGE = "최종 우승자 : ";
    private static final String WINNER_SEPARATOR = ", ";

    public void printRacingStart() {
        System.out.println(RESULT_START_MESSAGE);
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            printCarPosition(car);
        }
        System.out.println();
    }

    private void printCarPosition(Car car) {
        String position = POSITION_MARK.repeat(car.getPosition());
        System.out.println(car.getName() + NAME_SEPARATOR + position);
    }

    public void printWinners(List<String> winners) {
        String winnerNames = String.join(WINNER_SEPARATOR, winners);
        System.out.println(WINNER_MESSAGE + winnerNames);
    }
}
