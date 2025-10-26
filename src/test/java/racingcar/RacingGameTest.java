package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RacingGameTest {

    @Test
    void 경주_게임_생성_성공() {
        RacingGame game = new RacingGame(List.of("pobi", "woni", "jun"));
        assertThat(game.getCars()).hasSize(3);
    }

    @Test
    void 빈_자동차_목록으로_게임_생성시_예외_발생() {
        assertThatThrownBy(() -> new RacingGame(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("최소 1개 이상");
    }

    @Test
    void 중복된_자동차_이름으로_게임_생성시_예외_발생() {
        assertThatThrownBy(() -> new RacingGame(List.of("pobi", "pobi", "jun")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복될 수 없습니다");
    }

    @Test
    void 라운드_진행후_자동차_위치_변경() {
        RacingGame game = new RacingGame(List.of("pobi"));
        int initialPosition = game.getCars().get(0).getPosition();

        game.playRound();

        int finalPosition = game.getCars().get(0).getPosition();
        assertThat(finalPosition).isGreaterThanOrEqualTo(initialPosition);
    }

    @Test
    void 우승자_판별() {
        RacingGame game = new RacingGame(List.of("pobi", "woni"));

        List<String> winners = game.getWinners();

        assertThat(winners).isNotEmpty();
    }

    @Test
    void 여러_라운드_진행() {
        RacingGame game = new RacingGame(List.of("pobi", "woni", "jun"));

        for (int i = 0; i < 5; i++) {
            game.playRound();
        }

        List<String> winners = game.getWinners();
        assertThat(winners).isNotEmpty();
    }
}