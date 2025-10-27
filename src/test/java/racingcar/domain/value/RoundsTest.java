package racingcar.domain.value;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RoundsTest {

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 5, 10, 100})
    @DisplayName("1 이상의 양수로 라운드를 생성한다")
    void createRoundsWithPositive(int value) {
        // when
        Rounds rounds = new Rounds(value);

        // then
        assertThat(rounds.getValue()).isEqualTo(value);
    }

    @Test
    @DisplayName("0으로 라운드를 생성하면 예외가 발생한다")
    void createRoundsWithZero() {
        // when & then
        assertThatThrownBy(() -> new Rounds(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도할 회수는 1 이상이어야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -5, -100})
    @DisplayName("음수로 라운드를 생성하면 예외가 발생한다")
    void createRoundsWithNegative(int value) {
        // when & then
        assertThatThrownBy(() -> new Rounds(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도할 회수는 1 이상이어야 합니다.");
    }
}
