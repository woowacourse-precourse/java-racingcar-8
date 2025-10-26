package racingcar.view;

import racingcar.domain.Car;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.toString());
        }
        System.out.println(); // 라운드 간 공백
    }

    public static void printFinalWinners(List<String> winners) {
        String message = "최종 우승자 : " + String.join(", ", winners);
        System.out.println(message);
    }

    public static void printStartMessage() {
        System.out.println("\n실행 결과");
    }
}
