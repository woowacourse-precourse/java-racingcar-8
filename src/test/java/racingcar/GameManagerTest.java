package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GameManagerTest {

  @DisplayName("랜덤 값이 특정 범위이면 전진해야 하고, 그렇지 않으면 전진하지 않아야 한다")
  @Test
  void shouldMoveWhenRandomNumberIsGreaterThanOrEqualTo4() {
    GameManager gameManager = new GameManager(new ArrayList<>(), 0, null);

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

    GameManager gameManager = new GameManager(players, 0, null);

    assertThat(gameManager.getMaxPosition()).isEqualTo(3);
  }

  @DisplayName("우승자가 한 명일 때 한명의 우승자를 반환한다")
  @Test
  void getSingleWinner() {
    List<Player> players = List.of(new Player("pobi"), new Player("woni"), new Player("jun"));
    players.get(0).move();
    players.get(0).move();
    players.get(0).move();
    players.get(1).move();

    GameManager gameManager = new GameManager(players, 0, null);
    List<Player> winners = gameManager.getWinnersByPosition(3);

    assertThat(winners).hasSize(1);
    assertThat(winners.get(0).getName()).isEqualTo("pobi");
  }

  @DisplayName("우승자가 여러 명일 때 여러 명의 우승자를 반환한다")
  @Test
  void getMultipleWinners() {
    List<Player> players = List.of(new Player("pobi"), new Player("woni"), new Player("jun"));
    players.get(0).move();
    players.get(0).move();
    players.get(1).move();
    players.get(1).move();
    players.get(2).move();

    GameManager gameManager = new GameManager(players, 0, null);
    List<Player> winners = gameManager.getWinnersByPosition(2);

    assertThat(winners).hasSize(2);
    assertThat(winners).extracting(Player::getName).containsExactlyInAnyOrder("pobi", "woni");
  }

  @DisplayName("getWinners()는 최대 위치의 우승자들을 반환해야 한다")
  @Test
  void getWinnersAutomatically() {
    List<Player> players = List.of(new Player("pobi"), new Player("woni"), new Player("jun"));
    players.get(0).move();
    players.get(0).move();
    players.get(1).move();
    players.get(1).move();
    players.get(2).move();

    GameManager gameManager = new GameManager(players, 0, null);
    List<Player> winners = gameManager.getWinners();

    assertThat(winners).hasSize(2);
    assertThat(winners).extracting(Player::getName).containsExactlyInAnyOrder("pobi", "woni");
  }

  @DisplayName("게임이 종료되지 않았으면 isGameOver는 false를 반환해야 한다")
  @Test
  void isNotGameOver() {
    List<Player> players = List.of(new Player("pobi"));
    GameManager gameManager = new GameManager(players, 3, null);

    assertThat(gameManager.isGameOver()).isFalse();
  }

  @DisplayName("게임이 종료되었으면 isGameOver는 true를 반환해야 한다")
  @Test
  void isGameOver() {
    List<Player> players = List.of(new Player("pobi"));
    GameManager gameManager = new GameManager(players, 0, null);

    assertThat(gameManager.isGameOver()).isTrue();
  }

  @DisplayName("한 라운드를 진행하면 각 플레이어가 랜덤 값에 따라 이동해야 한다")
  @Test
  void playRound() {
    List<Player> players = new ArrayList<>();
    players.add(new Player("pobi"));
    players.add(new Player("woni"));

    MockRandomNumberGenerator mockRandom = new MockRandomNumberGenerator(List.of(5, 2));
    GameManager gameManager = new GameManager(players, 1, mockRandom);

    gameManager.playRound();

    assertThat(players.get(0).getPosition()).isEqualTo(1);
    assertThat(players.get(1).getPosition()).isEqualTo(0);
  }

  @DisplayName("여러 라운드를 진행하면 누적으로 이동해야 한다")
  @Test
  void playMultipleRounds() {
    List<Player> players = new ArrayList<>();
    players.add(new Player("pobi"));
    players.add(new Player("woni"));

    MockRandomNumberGenerator mockRandom = new MockRandomNumberGenerator(List.of(5, 2, 8, 4));
    GameManager gameManager = new GameManager(players, 2, mockRandom);

    gameManager.playRound();
    gameManager.playRound();

    assertThat(players.get(0).getPosition()).isEqualTo(2);
    assertThat(players.get(1).getPosition()).isEqualTo(1);
    assertThat(gameManager.isGameOver()).isTrue();
  }

  @DisplayName("게임이 종료된 후 playRound를 호출하면 예외가 발생한다")
  @Test
  void cannotPlayRoundAfterGameOver() {
    List<Player> players = List.of(new Player("pobi"));
    GameManager gameManager = new GameManager(players, 0, null);

    assertThatThrownBy(gameManager::playRound)
        .isInstanceOf(IllegalStateException.class)
        .hasMessageContaining("게임이 이미 종료되었습니다");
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
}
