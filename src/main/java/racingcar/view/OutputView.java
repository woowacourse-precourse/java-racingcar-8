package racingcar.view;

import java.util.List;
import racingcar.domain.Player;

public class OutputView {
    public void writeResultMessage() {
        System.out.println("\n실행 결과");
    }

    public void writeRoundResult(List<Player> players) {
        for (Player player : players) {
            System.out.println(player.getName() + " : " + "-".repeat(player.getPosition()));
        }
        System.out.println();
    }

    public void writeWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
