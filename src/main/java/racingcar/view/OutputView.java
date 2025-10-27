package racingcar.view;

import java.util.List;
import racingcar.model.Car;

public class OutputView {

    public static void printRaceStart() {
        System.out.println("실행 결과");
    }

    public static void printRoundResult(List<Car> carList) {
        for (Car car : carList) {
            StringBuilder currentPosition = new StringBuilder();
            for (int i = 0; i < car.getPosition(); i++) {
                currentPosition.append("-");
            }
            System.out.printf("%s : %s\n",car.getName(), currentPosition);
        }
        System.out.println();
    }

    public static void printWinners(List<Car> winnerList) {
        List<String> winnerNames = winnerList.stream().map(Car::getName).toList();
        String winners = String.join(",", winnerNames);
        System.out.printf("최종 우승자 : %s", winners);
    }
}
