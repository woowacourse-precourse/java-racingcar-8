package racingcar.domain.racing.strategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class ThresholdMoveStrategyTest {

    private ThresholdMoveStrategy strategy;

    @BeforeEach
    void setUp() {
        strategy = new ThresholdMoveStrategy();
    }

    @DisplayName("입력값이 임계값(4) 이상이면 전진한다")
    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    void should_Move_When_ValueIsAboveOrEqualToThreshold(int value) {
        // when
        int movement = strategy.decideMovement(value);

        // then
        assertThat(movement).isEqualTo(1);
    }

    @DisplayName("입력값이 임계값(4) 미만이면 정지한다")
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    void should_NotMove_When_ValueIsBelowThreshold(int value) {
        // when
        int movement = strategy.decideMovement(value);

        // then
        assertThat(movement).isEqualTo(0);
    }
}

