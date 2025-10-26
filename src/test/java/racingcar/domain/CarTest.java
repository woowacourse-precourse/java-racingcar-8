package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.domain.Car.MAX_NAME_LENGTH;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.strategy.AlwaysMoveStrategy;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.NeverMoveStrategy;

class CarTest {

    // --- 상수 정의 ---
    private static final MoveStrategy ALWAYS_MOVE = new AlwaysMoveStrategy();
    private static final MoveStrategy NEVER_MOVE = new NeverMoveStrategy();

    private static final String VALID_SHORTEST_NAME = "a";
    private static final String VALID_LONGEST_NAME = "b".repeat(MAX_NAME_LENGTH);
    private static final String INVALID_OVER_MAX_NAME = "x".repeat(MAX_NAME_LENGTH + 1);

    // --- 테스트 ---

    @Nested
    @DisplayName("유효성 검증")
    class ValidationTest {

        @ParameterizedTest
        @NullSource
        @EmptySource
        @ValueSource(strings = {" ", "   "})
        @DisplayName("자동차 이름이 null이거나 공백이면 예외가 발생해야 한다")
        void shouldThrowExceptionWhenCarNameIsNullOrBlank(String invalidName) {
            // when & then
            assertThatThrownBy(() -> new Car(invalidName, ALWAYS_MOVE))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("자동차 이름이 최대 길이를 초과하면 예외가 발생해야 한다")
        void shouldThrowExceptionWhenCarNameExceedsMaxLength() {
            // when & then
            assertThatThrownBy(() -> new Car(INVALID_OVER_MAX_NAME, ALWAYS_MOVE))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest
        @MethodSource("validCarNamesSource")
        @DisplayName("유효한 이름이면 자동차 생성 시 이름과 distance 정상적으로 설정되어야 한다")
        void shouldCreateCarWhenNameIsValid(String validName) {
            // when
            Car car = new Car(validName, ALWAYS_MOVE);

            // then
            assertThat(car.getName())
                    .isEqualTo(validName);

            assertThat(car.getDistance())
                    .isZero();
        }

        private static Stream<String> validCarNamesSource() {
            return Stream.of(VALID_SHORTEST_NAME, VALID_LONGEST_NAME);
        }

    }

    @Nested
    @DisplayName("기능 검증")
    class BehaviorTest {

        @Test
        @DisplayName("move() 호출 시 moveStrategy.canMove()가 true면 distance 증가")
        void shouldIncreaseDistanceWhenStrategyAllows() {
            // given
            Car car = new Car(VALID_SHORTEST_NAME, ALWAYS_MOVE);

            // when
            car.move();

            // then
            assertThat(car.getDistance())
                    .isEqualTo(1);
        }

        @Test
        @DisplayName("move() 호출 시 moveStrategy.canMove()가 false면 distance 유지")
        void shouldNotIncreaseDistanceWhenStrategyDisallows() {
            // given
            Car car = new Car(VALID_SHORTEST_NAME, NEVER_MOVE);

            // when
            car.move();

            // then
            assertThat(car.getDistance())
                    .isZero();
        }

        @Test
        @DisplayName("fartherCar()는 더 멀리 이동한 자동차를 반환해야 한다")
        void shouldReturnFartherCarWhenCompared() {
            // given
            Car fartherCar = new Car(VALID_LONGEST_NAME, ALWAYS_MOVE);
            Car closerCar = new Car(VALID_SHORTEST_NAME, NEVER_MOVE);

            // when
            fartherCar.move();
            Car result = fartherCar.fartherCar(closerCar);

            // then
            assertThat(result.getName())
                    .isEqualTo(VALID_LONGEST_NAME);
        }

        @Test
        @DisplayName("두 자동차가 같은 위치이면 isSamePositionAs()는 true를 반환해야 한다")
        void shouldReturnTrueWhenCarsHaveSamePosition() {
            // given
            Car car1 = new Car(VALID_SHORTEST_NAME, ALWAYS_MOVE);
            Car car2 = new Car(VALID_LONGEST_NAME, ALWAYS_MOVE);

            // when
            car1.move();
            car2.move();

            // then
            assertThat(car1.isSamePositionAs(car2))
                    .isTrue();
        }

        @Test
        @DisplayName("두 자동차가 다른 위치이면 isSamePositionAs()는 false를 반환해야 한다")
        void shouldReturnFalseWhenCarsHaveDifferentPosition() {
            // given
            Car car1 = new Car(VALID_SHORTEST_NAME, ALWAYS_MOVE);
            Car car2 = new Car(VALID_LONGEST_NAME, NEVER_MOVE);

            // when
            car1.move();
            car2.move();

            // then
            assertThat(car1.isSamePositionAs(car2))
                    .isFalse();
        }
    }
}
