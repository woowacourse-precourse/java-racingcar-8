package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PlayerTest {

    @Test
    @DisplayName("자동차 이름이 5자가 초과하면 예외가 발생한다")
    void createPlayerWithLongName() {
        assertThatThrownBy(() -> new Player("seokhyunpark"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이름은 5자 이하만 가능합니다.");
    }

    @Test
    @DisplayName("자동차가 정상적으로 생성된다")
    void createPlayer() {
        Player player = new Player("park");

        assertThat(player.getName()).isEqualTo("park");
        assertThat(player.getPosition()).isEqualTo(0);
    }
}
