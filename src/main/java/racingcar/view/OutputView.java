package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.TurnSnapshot;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OutputView {
    public static void showWinners(List<Car> winners) {
        if (winners.isEmpty()) {
            throw new IllegalArgumentException("우승자가 아직 결정되지 않았습니다. ");
        }

        String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));

        System.out.println("최종 우승자 : " + winnerNames);
    }

    public static void displayGameHistory(List<TurnSnapshot> history) {
        System.out.println("\n실행 결과");

        Map<Integer, List<TurnSnapshot>> turnGroups = history.stream()
                .collect(Collectors.groupingBy(TurnSnapshot::turn));

        turnGroups.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> printTurn(entry.getValue()));
    }

    private static void printTurn(List<TurnSnapshot> snapshots) {
        snapshots.forEach(snapshot ->
                System.out.println(
                        snapshot.car().getName() + " : " +
                        "-".repeat(snapshot.currentDistance())
                )
        );
        System.out.println();
    }
}
