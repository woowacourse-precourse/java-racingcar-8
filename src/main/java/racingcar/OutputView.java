package racingcar;

import java.util.List;

public class OutputView {
    private final String ROUND_RESULT_MESSAGE = "실행 결과";

    public void printRoundResult(List<Car> cars) {
        System.out.println(ROUND_RESULT_MESSAGE);
        for (Car car : cars) {
            System.out.println(car.toString());
        }
        System.out.println();

    }
}
