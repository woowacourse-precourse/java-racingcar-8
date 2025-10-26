package racingcar.view;

import racingcar.dto.CarStatus;

import java.util.List;

public class OutputView {
    public void printStart() {
        System.out.println("\n실행 결과");
    }

    public void printRound(final List<CarStatus> carStatuses) {
        carStatuses.forEach(status -> {
            System.out.println(status.name() + " : " + "-".repeat(status.position()));
        });
        System.out.println();
    }

    public void printWinners(final List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
