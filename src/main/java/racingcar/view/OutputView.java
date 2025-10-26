package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {
    private static final String RESULT_HEADER_MESSAGE = "실행 결과";
    private static final String WINNER_MESSAGE = "최종 우승자 : ";

    public void printRoundResultHeader() {
        System.out.println("\n" + RESULT_HEADER_MESSAGE);
    }

    public void printRoundResult(List<Car> carList) {
        for (Car car : carList) {
            System.out.println(car.getProgressBar());
        }
        System.out.println();
    }

    public void printWinners(List<String> winnerList) {
        String winnersOutput = String.join(", ", winnerList);
        System.out.println(WINNER_MESSAGE + winnersOutput);
    }
}
