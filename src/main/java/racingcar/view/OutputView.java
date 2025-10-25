package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String bar = "-".repeat(car.getPosition());
            System.out.println(car.getName() + " : " + bar);
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    public void printRoundHeader() {
        System.out.println("\n실행 결과");
    }
}
