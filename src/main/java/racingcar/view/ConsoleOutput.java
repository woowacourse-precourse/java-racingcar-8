package racingcar.view;

import racingcar.domain.CarSnapshot;

import java.util.List;

public final class ConsoleOutput {
    public void printRound(List<CarSnapshot> round) {
        for (CarSnapshot s : round) {
            System.out.println(s.name() + " : " + "-".repeat(s.position()));
        }
    }
    public void printWinners(List<String> winners) {
        System.out.println();
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
