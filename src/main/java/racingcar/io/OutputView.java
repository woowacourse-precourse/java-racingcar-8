package racingcar.io;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    private OutputView() {
    }

    public static void showResultMessage() {
        System.out.println("실행 결과");
    }


    public static void showCarStatus(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car);
        }
        System.out.println();
    }

    public static void showWinners(List<Car> winners) {
        System.out.print("최종 우승자 : ");

        List<String> winnerNames = winners.stream()
                .map(Car::getName)
                .toList();

        System.out.println(String.join(",", winnerNames));
    }
}
