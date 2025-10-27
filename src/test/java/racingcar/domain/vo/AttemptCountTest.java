package racingcar.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("경주 횟수에 대해 검증한다.")
class AttemptCountTest {

    @Nested
    @DisplayName("정상 동작 테스트")
    class HappyPathTests {

        @Test
        @DisplayName("양의 정수는 허용한다.")
        void 양의_정수() {
            // given & when
            AttemptCount attemptCount = new AttemptCount(3);

            // then
            assertThat(attemptCount.getValue()).isEqualTo(3);
        }
    }

    @Nested
    @DisplayName("예외 및 엣지 케이스 테스트")
    class EdgeCaseTests {

        @Test
        @DisplayName("0은 예외가 발생한다.")
        void zero() {
            assertThatThrownBy(() -> new AttemptCount(0))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("경주 횟수는 양의 정수여야 합니다.");
        }

        @Test
        @DisplayName("음수는 예외가 발생한다.")
        void 음의_정수() {
            assertThatThrownBy(() -> new AttemptCount(-3))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("경주 횟수는 양의 정수여야 합니다.");
        }
    }
}