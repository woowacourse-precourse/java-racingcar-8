package racingcar.model.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.exception.RoundsBlankException;
import racingcar.model.exception.RoundsOutOfBoundException;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RoundsTest {
    @Test
    @DisplayName("시도 횟수가 " + Rounds.MIN_ROUNDS + "보다 작을때 RoundsOutOfBoundException을 던진다")
    void outOfBoundMinRoundTest() {
        // given
        String rounds = "0";
        // when //then
        assertRounds(rounds);
    }

    @Test
    @DisplayName("시도 횟수가 " + Rounds.MAX_ROUNDS + "보다 클때 RoundsOutOfBoundException을 던진다")
    void outOfBoundMaxRoundTest() {
        // given
        String rounds = "101";
        // when // then
        assertThatThrownBy(() -> Rounds.of(rounds))
                .isInstanceOf(RoundsOutOfBoundException.class);
    }

    @Test
    @DisplayName("라운드가 비었을때(Blank) RoundsBlankException예외를 던진다")
    void blankRoundsTest() {
        // given
        String rounds = " ";
        // when // then
        assertThatThrownBy(() -> Rounds.of(rounds))
                .isInstanceOf(RoundsBlankException.class);
    }

    private void assertRounds(String rounds) {
        assertThatThrownBy(() -> Rounds.of(rounds))
                .isInstanceOf(RoundsOutOfBoundException.class);
    }
}