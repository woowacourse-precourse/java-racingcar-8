package racingcar.view;

import racingcar.model.Car;

import java.util.List;

import static racingcar.view.ViewMessage.RACING_RESULT_INFO;
import static racingcar.view.ViewMessage.WINNER_INFO;

public class OutputView {

    public static final String NEW_LINE = "\n";
    public static final String WINNER_NAME_DELIMITER = ", ";

    public void printRoundResult(String roundResult) {
        System.out.println(RACING_RESULT_INFO.getMessage() + roundResult);
    }

    public void printWinnerNames(List<Car> winners) {
        String winnerNames = String.join(WINNER_NAME_DELIMITER, winners.stream().map(Car::getName).toList());
        System.out.println(WINNER_INFO.getMessage() + winnerNames);
    }

}
