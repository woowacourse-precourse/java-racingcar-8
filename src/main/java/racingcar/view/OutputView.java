package racingcar.view;

import racingcar.domain.Car;

import java.util.List;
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
}
