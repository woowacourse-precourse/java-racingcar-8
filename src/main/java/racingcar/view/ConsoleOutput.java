package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public final class ConsoleOutput {
    public void printRound(List<Car> cars) {
        for (Car c : cars) {
            System.out.println(c.name() + " : " + "-".repeat(c.position()));
        }
    }
    public void printWinners(List<String> winners) {
        System.out.println();
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
