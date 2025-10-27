package racingcar.view;

import racingcar.model.Player;
import racingcar.model.dto.RaceResult;
import racingcar.model.dto.RaceSnapshotDTO;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public void printResult(RaceResult result) {
        System.out.println("실행 결과");

        printRoundSnapshots(result.snapshots());

        printWinners(result.winners());
    }

    private void printRoundSnapshots(List<List<RaceSnapshotDTO>> snapshots) {
        for (List<RaceSnapshotDTO> snapshot : snapshots) {
            for (RaceSnapshotDTO player : snapshot) {
                System.out.println(player.name() + " : " + "-".repeat(player.moved()));
            }
            System.out.println();
        }
    }

    private void printWinners(List<RaceSnapshotDTO> winners) {
        String winner = winners.stream().
                map(RaceSnapshotDTO::name).
                collect(Collectors.joining(", "));

        System.out.println("최종 우승자 : " + winner);
    }
}
