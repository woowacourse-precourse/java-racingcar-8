package racingcar;

import java.util.List;

public final class OutputView {
    private OutputView() {}

    public static void printRound(final List<Car> cars) {
        for (Car c : cars) {
            System.out.println(c.getName() + " : " + "-".repeat(c.getPosition()));
        }
        System.out.println();
    }

    public static void printWinners(final List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}