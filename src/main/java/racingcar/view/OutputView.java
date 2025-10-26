package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    public static void printStartMessage() {
        System.out.println("자동차 경주 게임을 시작합니다. ");
    }

    public static void printErrorMessage(String message) {
        System.out.println("[ERROR] " + message);
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.printf("%s : %s\n", car.getName(), car.getCurrentPosition());
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        String winnerNames = String.join(", ", winners);
        System.out.printf("최종 우승자 : %s\n", winnerNames);
    }
}
