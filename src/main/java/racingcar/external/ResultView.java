package racingcar.external;

import java.util.List;
import racingcar.domain.race.RaceResult.CarSnapshot;

public class ResultView {
    private static final String WINNER_MESSAGE = "최종 우승자 : %s";
    private static final String HEADER_MESSAGE = "실행 결과";

    public void printRound(CarSnapshot shot) {
        String bar = "-".repeat(shot.position());
        printLine(shot.name() + " : " + bar);
    }

    public void printRoundBlock(List<CarSnapshot> snapshots) {
        snapshots.forEach(this::printRound);
        printLine(""); // 공백 줄
    }

    public void printWinners(List<String> winners) {
        printLine(String.format(WINNER_MESSAGE, String.join(", ", winners)));
    }

    public void printHeader() {
        printLine(""); // 공백 줄
        printLine(HEADER_MESSAGE);
    }

    private void printLine(String message) {
        System.out.println(message);
    }
}
