package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    public static void printExecutionHeader() {
        System.out.println("실행 결과");
    }

    public static void printRound(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + progressBar(car.getPosition()));
        }
        System.out.println();
    }

    private static String progressBar(int position) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < position; i++) {
            sb.append('-');
        }
        return sb.toString();
    }

    public static void printWinners(List<Car> winners) {
        String joined = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(","));
        System.out.println("최종 우승자 : " + joined);
    }
}

