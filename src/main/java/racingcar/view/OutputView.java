package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;
import java.util.stream.Collectors;

public final class OutputView {
    private OutputView() {}

    public static void printExecutionHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printLine(final String line) {
        System.out.println(line);
    }

    public static void printTodo(final String note) {
        System.out.println(note);
    }

    public static String formatCarProgress(final Car car) {
        String dashes = "-".repeat(car.position());
        return car.name() + " : " + dashes;
    }

    public static String formatWinners(final List<String> winners) {
        String joined = winners.stream().collect(Collectors.joining(", "));
        return "최종 우승자 : " + joined;
    }

    public static void printProgressOf(final Cars cars) {
        for (Car car : cars.values()) {
            System.out.println(formatCarProgress(car));
        }
    }

    public static void printWinners(final List<String> winners) {
        System.out.println(formatWinners(winners));
    }
}
