package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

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
        throw new UnsupportedOperationException("아직 미구현");
    }

    public static String formatWinners(final List<String> winners) {
        throw new UnsupportedOperationException("아직 미구현");
    }
}
