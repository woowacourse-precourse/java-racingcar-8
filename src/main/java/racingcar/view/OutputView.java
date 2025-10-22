package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {
    private static final String EXECUTION_RESULT_MESSAGE = "\n실행 결과";

    public void printExecutionResult() {
        System.out.println(EXECUTION_RESULT_MESSAGE);
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }
}
