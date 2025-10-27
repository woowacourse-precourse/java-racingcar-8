package racingcar;

import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class GameManager {
  private List<Player> players;
  private int tryCount;

  public GameManager(List<Player> players, int tryCount) {
    this.players = players;
    this.tryCount = tryCount;
  }

  public void startGame() {
    while (!isGameOver()) {
      proceedRound();
    }
  }

  private int getRandomNumber() {
    return Randoms.pickNumberInRange(0, 9);
  }

  private void printScoreboard() {
    for (Player player : players) {
      System.out.println(player.getName() + " : " + "-".repeat(player.getPosition()));
    }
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
