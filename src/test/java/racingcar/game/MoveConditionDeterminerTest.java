package racingcar.game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class MoveConditionDeterminerTest {

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    @DisplayName("4 이상의 값일 때 전진 판정(true)을 반환한다")
    void determineMoveCondition_ShouldReturnTrue_WhenValueIsFourOrMore(int randomValue) {
        // when
        boolean result = MovementDeterminer.shouldMove(randomValue);

        // then
        assertThat(result).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("3 이하의 값일 때 정지 판정(false)을 반환한다")
    void determineMoveCondition_ShouldReturnFalse_WhenValueIsThreeOrLess(int randomValue) {
        // when
        boolean result = MovementDeterminer.shouldMove(randomValue);

        // then
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("경계값 테스트: 4는 전진 판정을 반환한다")
    void determineMoveCondition_BoundaryValue_Four() {
        // given
        int randomValue = 4;

        // when
        boolean result = MovementDeterminer.shouldMove(randomValue);

        // then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("경계값 테스트: 3은 정지 판정을 반환한다")
    void determineMoveCondition_BoundaryValue_Three() {
        // given
        int randomValue = 3;

        // when
        boolean result = MovementDeterminer.shouldMove(randomValue);

        // then
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("반환값이 boolean 타입인지 확인한다")
    void determineMoveCondition_ReturnType() {
        // when
        boolean result = MovementDeterminer.shouldMove(5);

        // then
        assertThat(result).isInstanceOf(Boolean.class);
    }
}
