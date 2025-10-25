package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.domain.Game;

import java.util.Collections;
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
    void 게임_유일값아님_예외_테스트() {
        assertThatThrownBy(() -> Game.buildGame(List.of("pobi","woni","pobi")))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
