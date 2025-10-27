package racingcar.presentaion;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    public void printRoundResult(Car[] cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getCurrentPosition()));
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
