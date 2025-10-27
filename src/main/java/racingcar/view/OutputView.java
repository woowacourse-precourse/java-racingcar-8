package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {
    public void printMessage() {
        System.out.println("\n실행결과");
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car :
                cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        String result = String.join(",", winners);
        System.out.println("최종 우승자 : " + result);
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}
