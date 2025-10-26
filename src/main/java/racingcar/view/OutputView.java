package racingcar.view;

import racingcar.model.Player;
import racingcar.model.RaceResult;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public void printResult(RaceResult result) {
        System.out.println("실행 결과");

        printRoundSnapshots(result.getSnapshots());

        printWinners(result.getWinners());
    }

    private void printRoundSnapshots(List<List<Player>> snapshots) {
        for (List<Player> snapshot : snapshots) {
            for (Player player : snapshot) {
                System.out.println(player.getName() + " : " + "-".repeat(player.getMoved()));
            }
            System.out.println();
        }
        System.out.println();
    }

    private void printWinners(List<Player> winners) {
        String winner = winners.stream().
                map(Player::getName).
                collect(Collectors.joining(","));

        System.out.println("최종 우승자 : " + winner);
    }
}
