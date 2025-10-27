package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import camp.nextstep.edu.missionutils.Randoms;

public class GameManager {
  private List<Player> players;
  private int tryCount;

  public GameManager(List<Player> players, int tryCount) {
    this.players = players;
    this.tryCount = tryCount;
  }

  public void startGame() {
    printStartMessage();

    while (!isGameOver()) {
      proceedRound();
    }

    printWinners();
  }

  private void printStartMessage() {
    System.out.println("");
    System.out.println("실행 결과");
  }

  private void printWinners() {
    int maxPosition = getMaxPosition();
    List<Player> winners = getWinners(maxPosition);

    System.out.println("최종 우승자 : " + winners.stream().map(Player::getName).collect(Collectors.joining(", ")));
  }

  private List<Player> getWinners(int maxPosition) {
    List<Player> winners = new ArrayList<>();

    for (Player player : players) {
      if (player.getPosition() == maxPosition) {
        winners.add(player);
      }
    }

    return winners;
  }

  private int getMaxPosition() {
    int maxPosition = 0;

    for (Player player : players) {
      if (player.getPosition() > maxPosition) {
        maxPosition = player.getPosition();
      }
    }

    return maxPosition;
  }

  private int getRandomNumber() {
    return Randoms.pickNumberInRange(0, 9);
  }

  private void printScoreboard() {
    for (Player player : players) {
      System.out.println(player.getName() + " : " + "-".repeat(player.getPosition()));
    }

    System.out.println("");
  }

  private void decreasTryCount() {
    tryCount--;
  }

  private void proceedRound() {
    for (Player player : players) {
      if (getRandomNumber() >= 4) {
        player.move();
      }
    }

    printScoreboard();
    decreasTryCount();
  }

  private boolean isGameOver() {
    return tryCount == 0;
  }

}
