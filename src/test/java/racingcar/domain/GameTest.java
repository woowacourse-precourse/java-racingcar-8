package racingcar.domain;

import org.junit.jupiter.api.Test;
import racingcar.domain.Game;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class GameTest {

    @Test
    void 게임_객체생성_테스트() {
        assertThatCode(() -> Game.buildGame(List.of("pobi", "woni")))
                .doesNotThrowAnyException();
    }

    @Test
    void 게임_입력값없음_예외_테스트() {
        assertThatThrownBy(() -> Game.buildGame(List.of("")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 게임_자동차유일값아님_예외_테스트() {
        assertThatThrownBy(() -> Game.buildGame(List.of("pobi","woni","pobi")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 게임_자동차한대_예외_테스트() {
        assertThatThrownBy(() -> Game.buildGame(List.of("pobi")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
