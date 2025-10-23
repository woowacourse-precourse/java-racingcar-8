package racingcar.view;

import racingcar.dto.Cars;
import racingcar.dto.Winners;
import racingcar.model.Car;

public class OutputView {

    private final static String MOVE_LINE = "-";
    private final static String WINNER_PROMPT = "최종 우승자 : ";

    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printRoundResult(Cars cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + MOVE_LINE.repeat(car.getPosition()));
        }
    }

    public void printResult(Winners winners) {
        System.out.println(WINNER_PROMPT + winners.formatWinner());
    }
}
