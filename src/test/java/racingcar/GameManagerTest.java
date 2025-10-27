package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GameManagerTest {

  @DisplayName("랜덤 값이 특정 범위이면 전진해야 하고, 그렇지 않으면 전진하지 않아야 한다")
  @Test
  void shouldMoveWhenRandomNumberIsGreaterThanOrEqualTo4() {
    GameManager gameManager = new GameManager(new ArrayList<>(), 0, null, null);

    assertThat(gameManager.shouldMove(0)).isFalse();
    assertThat(gameManager.shouldMove(3)).isFalse();

    assertThat(gameManager.shouldMove(4)).isTrue();
    assertThat(gameManager.shouldMove(5)).isTrue();
    assertThat(gameManager.shouldMove(9)).isTrue();
  }

  @DisplayName("최대 위치를 올바르게 계산해야 한다")
  @Test
  void getMaxPosition() {
    List<Player> players = List.of(new Player("pobi"), new Player("woni"), new Player("jun"));
    players.get(0).move();
    players.get(0).move();
    players.get(0).move();
    players.get(1).move();

    GameManager gameManager = new GameManager(players, 0, null, null);

    assertThat(gameManager.getMaxPosition()).isEqualTo(3);
  }

  @DisplayName("우승자가 한 명일 때 한명의 우승자를 반환해야 한다")
  @Test
  void getSingleWinner() {
    List<Player> players = List.of(new Player("pobi"), new Player("woni"), new Player("jun"));
    players.get(0).move();
    players.get(0).move();
    players.get(0).move();
    players.get(1).move();

    GameManager gameManager = new GameManager(players, 0, null, null);
    List<Player> winners = gameManager.getWinners(3);

    assertThat(winners).hasSize(1);
    assertThat(winners.get(0).getName()).isEqualTo("pobi");
  }

  @DisplayName("우승자가 여러 명일 때 여러 명의 우승자를 반환해야 한다")
  @Test
  void getMultipleWinners() {
    List<Player> players = List.of(new Player("pobi"), new Player("woni"), new Player("jun"));
    players.get(0).move();
    players.get(0).move();
    players.get(1).move();
    players.get(1).move();
    players.get(2).move();

    GameManager gameManager = new GameManager(players, 0, null, null);
    List<Player> winners = gameManager.getWinners(2);

    assertThat(winners).hasSize(2);
    assertThat(winners).extracting(Player::getName).containsExactlyInAnyOrder("pobi", "woni");
  }

  static class MockRandomNumberGenerator implements RandomNumberGenerator {
    private final List<Integer> values;
    private int index = 0;

    public MockRandomNumberGenerator(List<Integer> values) {
      this.values = values;
    }

    @Override
    public int generate() {
      return values.get(index++);
    }
  }

  static class MockOutputView extends OutputView {
    private int scoreboardCallCount = 0;
    private int winnersCallCount = 0;

    @Override
    public void printScoreboard(List<Player> players) {
      scoreboardCallCount++;
    }

    @Override
    public void printWinners(List<Player> winners) {
      winnersCallCount++;
    }

    public int getScoreboardCallCount() {
      return scoreboardCallCount;
    }

    public int getWinnersCallCount() {
      return winnersCallCount;
    }
  }
}
