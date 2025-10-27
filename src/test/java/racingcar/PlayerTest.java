package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PlayerTest {
  @Test
  @DisplayName("자동차 포지션이 증가해야한다.")
  void move_player_position_test() {
    // given
    String name = "pobi";
    Player player = new Player(name);

    // when
    // then
    player.move();
    assertThat(player.getPosition()).isEqualTo(1);

    player.move();
    assertThat(player.getPosition()).isEqualTo(2);

  }
}
