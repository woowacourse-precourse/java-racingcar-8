package racingcar.view;

import racingcar.dto.Cars;
import racingcar.dto.Winners;
import racingcar.model.Car;

public class OutputView {

    private static final String RESULT_HEADER = "\n실행 결과";
    private static final String WINNER_PREFIX = "최종 우승자 : ";
    private static final String POSITION_FORMAT = "%s : %s";

    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printResultHeader() {
        System.out.println(RESULT_HEADER);
    }

    public void printRoundResult(Cars cars) {
        for (Car car : cars) {
            printCarPosition(car);
        }
        System.out.println();
    }

    private static void printCarPosition(Car car) {
        System.out.println(
            String.format(POSITION_FORMAT, car.getName(), car.getPositionDisplay())
        );
    }

    public void printResult(Winners winners) {
        System.out.println(WINNER_PREFIX + winners.formatWinner());
    }
}
