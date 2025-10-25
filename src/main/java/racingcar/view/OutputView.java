package racingcar.view;

import java.util.List;
import racingcar.domain.CarStatus;
import racingcar.domain.Cars;

public class OutputView {
    public static void printGameResultMessage() {
        System.out.println("실행 결과");
    }

    public static void printGameResult(Cars cars) {
        for (CarStatus status : cars.getGameStatus()) {
            System.out.println(status.getName() + " : " + "-".repeat(status.getPosition()));
        }
        System.out.println();
    }

    public static void printGameWinner(Cars cars) {
        List<String> winnerNames = cars.getWinnerNames();
        String winners = String.join(",", winnerNames);

        System.out.println("최종 우승자 : " + winners);
    }
}

