package racingcar.view.output;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {
    private static final String OUTPUT_MESSAGE = "실행 결과";
    private static final String WINNER_MESSAGE = "최종 우승자 : ";

    public void printStartMessage() {
        System.out.println();
        System.out.println(OUTPUT_MESSAGE);
    }

    public void printRoundResult(List<Car> carList) {
        for (Car car : carList) {
            System.out.println(car.getName() + " : " + car.getDisplayPosition());
        }
        System.out.println();
    }

    public void printWinners(List<String> winnerNames) {
        String result = String.join(", ", winnerNames);
        System.out.println(WINNER_MESSAGE + result);
    }
}