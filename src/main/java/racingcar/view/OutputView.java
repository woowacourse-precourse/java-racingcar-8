package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    private static final String PROGRESS_BAR = "-";

    public static void printExecutionResultMessage() {
        System.out.println("\n실행 결과");
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String progress = PROGRESS_BAR.repeat(car.getPosition());
            System.out.println(car.getName() + " : " + progress);
        }
        System.out.println(); // 각 라운드 후 공백 한 줄
    }

    public static void printWinners(List<String> winnerNames) {
        String winners = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + winners);
    }
}