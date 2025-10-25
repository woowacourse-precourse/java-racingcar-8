package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingGameTest {

    @Test
    @DisplayName("정상적인 경주 게임 생성")
    void createRacingGame() {
        RacingGame racingGame = new RacingGame(List.of("pobi", "woni"), 3);
        
        assertThat(racingGame.getAttemptCount()).isEqualTo(3);
        assertThat(racingGame.getCars()).hasSize(2);
        assertThat(racingGame.getCars().get(0).getName()).isEqualTo("pobi");
        assertThat(racingGame.getCars().get(1).getName()).isEqualTo("woni");
    }

    @Test
    @DisplayName("빈 자동차 이름 목록으로 경주 게임 생성 시 예외")
    void createRacingGameWithEmptyCarNames() {
        assertThatThrownBy(() -> new RacingGame(List.of(), 3))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    @Test
    @DisplayName("null 자동차 이름 목록으로 경주 게임 생성 시 예외")
    void createRacingGameWithNullCarNames() {
        assertThatThrownBy(() -> new RacingGame(null, 3))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    @Test
    @DisplayName("음수 시도 횟수로 경주 게임 생성 시 예외")
    void createRacingGameWithNegativeAttemptCount() {
        assertThatThrownBy(() -> new RacingGame(List.of("pobi"), -1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 양수여야 합니다.");
    }

    @Test
    @DisplayName("0 시도 횟수로 경주 게임 생성 시 예외")
    void createRacingGameWithZeroAttemptCount() {
        assertThatThrownBy(() -> new RacingGame(List.of("pobi"), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 양수여야 합니다.");
    }

    @Test
    @DisplayName("라운드 진행")
    void playRound() {
        RacingGame racingGame = new RacingGame(List.of("pobi", "woni"), 1);
        MoveStrategy moveStrategy = new TestMoveStrategy(4, 3);
        
        racingGame.playRound(moveStrategy);
        
        List<String> results = racingGame.getCarDisplayStrings();
        assertThat(results).hasSize(2);
        assertThat(results.get(0)).isEqualTo("pobi : -");
        assertThat(results.get(1)).isEqualTo("woni : ");
    }

    @Test
    @DisplayName("우승자 판별")
    void getWinner() {
        RacingGame racingGame = new RacingGame(List.of("pobi", "woni"), 1);
        MoveStrategy moveStrategy = new TestMoveStrategy(4, 3);
        
        racingGame.playRound(moveStrategy);
        Winner winner = racingGame.getWinner();
        
        assertThat(winner.getWinnerNames()).containsExactly("pobi");
    }

    private static class TestMoveStrategy implements MoveStrategy {
        private final int[] values;
        private int index = 0;

        public TestMoveStrategy(int... values) {
            this.values = values;
        }

        @Override
        public int generateRandomValue() {
            return values[index++ % values.length];
        }
    }
}
