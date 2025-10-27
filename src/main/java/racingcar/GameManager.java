package racingcar;

import java.util.ArrayList;
import java.util.List;

public class GameManager {
  private final List<Player> players;
  private int tryCount;
  private final RandomNumberGenerator randomNumberGenerator;
  private final OutputView outputView;

  public GameManager(List<Player> players, int tryCount,
      RandomNumberGenerator randomNumberGenerator, OutputView outputView) {
    this.players = players;
    this.tryCount = tryCount;
    this.randomNumberGenerator = randomNumberGenerator;
    this.outputView = outputView;
  }

  public void startGame() {
    outputView.printStartMessage();

    while (!isGameOver()) {
      proceedRound();
    }

    printWinners();
  }

  private void printWinners() {
    int maxPosition = getMaxPosition();
    List<Player> winners = getWinners(maxPosition);
    outputView.printWinners(winners);
  }

  List<Player> getWinners(int maxPosition) {
    List<Player> winners = new ArrayList<>();

    for (Player player : players) {
      if (player.getPosition() == maxPosition) {
        winners.add(player);
      }
    }

    return winners;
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

  boolean shouldMove(int randomNumber) {
    return randomNumber >= 4;
  }

  private void decreasTryCount() {
    tryCount--;
  }

  private void proceedRound() {
    for (Player player : players) {
      if (shouldMove(randomNumberGenerator.generate())) {
        player.move();
      }
    }

    outputView.printScoreboard(players);
    decreasTryCount();
  }

  private boolean isGameOver() {
    return tryCount == 0;
  }

}
