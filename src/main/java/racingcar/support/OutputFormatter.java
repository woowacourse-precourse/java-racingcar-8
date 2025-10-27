package racingcar.support;

import racingcar.domain.Car;

import java.util.List;

public class OutputFormatter {
    public void printRound(List<Car> cars) {
        for (Car c : cars) {
            System.out.println(c.getName() + " : " + "-".repeat(c.getDistance()));
        }
        System.out.println();
    }

    public void printWinner(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
