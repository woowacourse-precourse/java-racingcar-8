package racingcar.strategy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("MovementStrategy 인터페이스")
class MovementStrategyTest {

    @Nested
    @DisplayName("RandomMovementStrategy")
    class RandomMovementStrategyTest {

        @Test
        @DisplayName("랜덤 값이 4 이상이면 true를 반환한다")
        void shouldMove_shouldReturnTrue_whenRandomNumberIsFourOrMore() {
            // given
            MovementStrategy strategy = new RandomMovementStrategy();

            // when & then
            assertRandomNumberInRangeTest(
                () -> {
                    boolean result = strategy.shouldMove();
                    assertThat(result).isTrue();
                },
                4, 5, 6, 7, 8, 9
            );
        }

        @Test
        @DisplayName("랜덤 값이 3 이하이면 false를 반환한다")
        void shouldMove_shouldReturnFalse_whenRandomNumberIsThreeOrLess() {
            // given
            MovementStrategy strategy = new RandomMovementStrategy();

            // when & then
            assertRandomNumberInRangeTest(
                () -> {
                    boolean result = strategy.shouldMove();
                    assertThat(result).isFalse();
                },
                0, 1, 2, 3
            );
        }

        @Test
        @DisplayName("경계값 테스트: 정확히 4일 때 true를 반환한다")
        void shouldMove_shouldReturnTrue_whenRandomNumberIsExactlyFour() {
            // given
            MovementStrategy strategy = new RandomMovementStrategy();

            // when & then
            assertRandomNumberInRangeTest(
                () -> {
                    boolean result = strategy.shouldMove();
                    assertThat(result).isTrue();
                },
                4
            );
        }

        @Test
        @DisplayName("경계값 테스트: 정확히 3일 때 false를 반환한다")
        void shouldMove_shouldReturnFalse_whenRandomNumberIsExactlyThree() {
            // given
            MovementStrategy strategy = new RandomMovementStrategy();

            // when & then
            assertRandomNumberInRangeTest(
                () -> {
                    boolean result = strategy.shouldMove();
                    assertThat(result).isFalse();
                },
                3
            );
        }

        @Test
        @DisplayName("여러 번 호출해도 각각 독립적으로 동작한다")
        void shouldMove_shouldWorkIndependently_onMultipleCalls() {
            // given
            MovementStrategy strategy = new RandomMovementStrategy();

            // when & then
            assertRandomNumberInRangeTest(
                () -> {
                    boolean result1 = strategy.shouldMove();
                    boolean result2 = strategy.shouldMove();
                    boolean result3 = strategy.shouldMove();

                    // 각 호출은 독립적이므로 개별 결과를 검증하지 않음
                    // 단, 예외가 발생하지 않는 것만 확인
                    assertThat(result1).isNotNull();
                    assertThat(result2).isNotNull();
                    assertThat(result3).isNotNull();
                },
                4, 3, 5
            );
        }
    }

    @Nested
    @DisplayName("FixedMovementStrategy")
    class FixedMovementStrategyTest {

        @Test
        @DisplayName("true로 생성하면 항상 true를 반환한다")
        void shouldMove_shouldAlwaysReturnTrue_whenCreatedWithTrue() {
            // given
            MovementStrategy strategy = new FixedMovementStrategy(true);

            // when
            boolean result = strategy.shouldMove();

            // then
            assertThat(result).isTrue();
        }

        @Test
        @DisplayName("false로 생성하면 항상 false를 반환한다")
        void shouldMove_shouldAlwaysReturnFalse_whenCreatedWithFalse() {
            // given
            MovementStrategy strategy = new FixedMovementStrategy(false);

            // when
            boolean result = strategy.shouldMove();

            // then
            assertThat(result).isFalse();
        }

        @Test
        @DisplayName("여러 번 호출해도 동일한 결과를 반환한다 - true 경우")
        void shouldMove_shouldReturnSameResult_onMultipleCalls_whenTrue() {
            // given
            MovementStrategy strategy = new FixedMovementStrategy(true);

            // when
            boolean result1 = strategy.shouldMove();
            boolean result2 = strategy.shouldMove();
            boolean result3 = strategy.shouldMove();

            // then
            assertThat(result1).isTrue();
            assertThat(result2).isTrue();
            assertThat(result3).isTrue();
        }

        @Test
        @DisplayName("여러 번 호출해도 동일한 결과를 반환한다 - false 경우")
        void shouldMove_shouldReturnSameResult_onMultipleCalls_whenFalse() {
            // given
            MovementStrategy strategy = new FixedMovementStrategy(false);

            // when
            boolean result1 = strategy.shouldMove();
            boolean result2 = strategy.shouldMove();
            boolean result3 = strategy.shouldMove();

            // then
            assertThat(result1).isFalse();
            assertThat(result2).isFalse();
            assertThat(result3).isFalse();
        }

        @Test
        @DisplayName("100번 호출해도 일관된 결과를 반환한다")
        void shouldMove_shouldReturnConsistentResult_onHundredCalls() {
            // given
            MovementStrategy strategy = new FixedMovementStrategy(true);

            // when
            for (int i = 0; i < 100; i++) {
                boolean result = strategy.shouldMove();

                // then
                assertThat(result).isTrue();
            }
        }
    }
}