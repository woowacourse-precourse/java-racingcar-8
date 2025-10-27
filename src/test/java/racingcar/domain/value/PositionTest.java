package racingcar.domain.value;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PositionTest {

    @Test
    @DisplayName("위치를 0으로 초기화한다")
    void createPositionWithZero() {
        // when
        Position position = new Position(0);

        // then
        assertThat(position.getValue()).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 5, 10, 100})
    @DisplayName("양수 또는 0인 위치를 생성한다")
    void createPositionWithPositive(int value) {
        // when
        Position position = new Position(value);

        // then
        assertThat(position.getValue()).isEqualTo(value);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -5, -100})
    @DisplayName("음수 위치는 예외가 발생한다")
    void createPositionWithNegative(int value) {
        // when & then
        assertThatThrownBy(() -> new Position(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("위치는 음수일 수 없습니다.");
    }

    @Test
    @DisplayName("moved 메서드는 위치를 1 증가시킨 새로운 Position을 반환한다")
    void moved() {
        // given
        Position position = new Position(3);

        // when
        Position moved = position.moved();

        // then
        assertThat(moved.getValue()).isEqualTo(4);
        assertThat(position.getValue()).isEqualTo(3); // 원본은 변하지 않음
    }

    @Test
    @DisplayName("0에서 moved를 호출하면 1이 된다")
    void movedFromZero() {
        // given
        Position position = new Position(0);

        // when
        Position moved = position.moved();

        // then
        assertThat(moved.getValue()).isEqualTo(1);
    }

    @Test
    @DisplayName("moved를 여러 번 호출하면 위치가 누적된다")
    void movedMultipleTimes() {
        // given
        Position position = new Position(0);

        // when
        Position moved1 = position.moved();
        Position moved2 = moved1.moved();
        Position moved3 = moved2.moved();

        // then
        assertThat(position.getValue()).isEqualTo(0);
        assertThat(moved1.getValue()).isEqualTo(1);
        assertThat(moved2.getValue()).isEqualTo(2);
        assertThat(moved3.getValue()).isEqualTo(3);
    }
}
