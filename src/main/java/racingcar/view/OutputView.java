package racingcar.view;

import racingcar.model.Car;

import java.util.List;

import static racingcar.view.ViewMessage.WINNER_INFO;

public class OutputView {

    private static final String WINNER_NAME_DELIMITER = ", ";

    public void printWinnerNames(List<Car> winners) {
        String winnerNames = String.join(WINNER_NAME_DELIMITER, winners.stream().map(Car::getName).toList());
        System.out.println(WINNER_INFO.getMessage() + winnerNames);
    }

    public void printGameResult(String gameResult) {
        System.out.println(gameResult);
    }

}
