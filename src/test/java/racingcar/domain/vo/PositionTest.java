package racingcar.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("위치 값을 검증한다.")
class PositionTest {

    @Nested
    @DisplayName("정상 동작 테스트")
    class HappyPathTests {
        @Test
        @DisplayName("0 -> 생성 성공")
        void zero() {
            // given & when
            Position p0 = new Position(0);

            // then
            assertThat(p0.getValue()).isEqualTo(0);
        }

        @Test
        @DisplayName("양수 -> 생성 성공")
        void 양수() {
            // given & when
            Position p3 = new Position(3);

            // then
            assertThat(p3.getValue()).isEqualTo(3);
        }
    }

    @Nested
    @DisplayName("예외 및 엣지 케이스 테스트")
    class EdgeCaseTests {

        @Test
        @DisplayName("음수 값 -> 예외 발생")
        void 음수_예외_발생() {
            assertThatThrownBy(() -> new Position(-1))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("위치는 음수일 수 없습니다.");
        }

        @Test
        @DisplayName("advance() -> 새 인스턴스로 값이 1 증가한다(불변)")
        void advance는_불변으로_값이_1_증가한다() {
            // given
            Position p = new Position(2);

            // when
            Position pNext = p.advance();

            // then
            assertThat(p.getValue()).isEqualTo(2);
            assertThat(pNext.getValue()).isEqualTo(3);
            assertThat(pNext).isNotSameAs(p);
        }
    }
}