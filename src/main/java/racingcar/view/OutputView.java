package racingcar.view;

import java.util.List;
import racingcar.model.Car;

public class OutputView {

    public static void printRaceStart() {
        System.out.println("실행 결과");
    }

    public static void printRoundResult(List<Car> carList) {
        for (Car car : carList) {
            System.out.printf("%s : %s\n",car.getName(), "-".repeat(Math.max(0, car.getPosition())));
        }
        System.out.println();
    }

    public static void printWinners(List<Car> winnerList) {
        List<String> winnerNames = winnerList.stream().map(Car::getName).toList();
        String winners = String.join(",", winnerNames);
        System.out.printf("최종 우승자 : %s", winners);
    }
}
