package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
  public void printStartMessage() {
    System.out.println("");
    System.out.println("실행 결과");
  }

  public void printScoreboard(List<Player> players) {
    for (Player player : players) {
      System.out.println(player.getName() + " : " + "-".repeat(player.getPosition()));
    }

    System.out.println("");
  }

  public void printWinners(List<Player> winners) {
    System.out.println("최종 우승자 : " + winners.stream()
        .map(Player::getName)
        .collect(Collectors.joining(", ")));
  }
}
