package racingcar;

import java.util.ArrayList;
import java.util.List;

public class GameManager {
  private final List<Player> players;
  private int tryCount;
  private final RandomNumberGenerator randomNumberGenerator;

  public GameManager(List<Player> players, int tryCount,
      RandomNumberGenerator randomNumberGenerator) {
    this.players = players;
    this.tryCount = tryCount;
    this.randomNumberGenerator = randomNumberGenerator;
  }

  public void playRound() {
    if (isGameOver()) {
      throw new IllegalStateException("게임이 이미 종료되었습니다.");
    }

    for (Player player : players) {
      if (shouldMove(randomNumberGenerator.generate())) {
        player.move();
      }
    }

    decreaseTryCount();
  }

  public boolean isGameOver() {
    return tryCount == 0;
  }

  public List<Player> getPlayers() {
    return new ArrayList<>(players);
  }

  public List<Player> getWinners() {
    int maxPosition = getMaxPosition();
    return getWinnersByPosition(maxPosition);
  }

  int getMaxPosition() {
    int maxPosition = 0;

    for (Player player : players) {
      if (player.getPosition() > maxPosition) {
        maxPosition = player.getPosition();
      }
    }

    return maxPosition;
  }

  List<Player> getWinnersByPosition(int maxPosition) {
    List<Player> winners = new ArrayList<>();

    for (Player player : players) {
      if (player.getPosition() == maxPosition) {
        winners.add(player);
      }
    }

    return winners;
  }

  boolean shouldMove(int randomNumber) {
    return randomNumber >= 4;
  }

  private void decreaseTryCount() {
    tryCount--;
  }

}
