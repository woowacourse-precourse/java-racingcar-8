package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.AlwaysMoveStrategy;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.NeverMoveStrategy;

class RacingCarsTest {

    // --- 상수 정의 ---
    private static final MoveStrategy ALWAYS_MOVE = new AlwaysMoveStrategy();
    private static final MoveStrategy NEVER_MOVE = new NeverMoveStrategy();

    private static final String NAME_A = "A";
    private static final String NAME_B = "B";
    private static final String NAME_C = "C";

    // --- 테스트 ---

    @Nested
    @DisplayName("유효성 검증")
    class ValidationTest {

        @Test
        @DisplayName("자동차가 2대 미만이면 예외가 발생해야 한다")
        void shouldThrowExceptionWhenCarCountIsLessThanTwo() {
            // given
            List<Car> cars = List.of(new Car(NAME_A, ALWAYS_MOVE));

            // when & then
            assertThatThrownBy(() -> new RacingCars(cars))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("자동차 이름이 중복되면 예외가 발생해야 한다")
        void shouldThrowExceptionWhenCarNamesAreDuplicated() {
            // given
            List<Car> cars = List.of(
                    new Car(NAME_A, ALWAYS_MOVE),
                    new Car(NAME_A, ALWAYS_MOVE)
            );

            // when & then
            assertThatThrownBy(() -> new RacingCars(cars))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("유효한 자동차 목록이면 정상 생성")
        void shouldCreateSuccessfullyWithValidCars() {
            // given
            List<Car> cars = List.of(
                    new Car(NAME_A, ALWAYS_MOVE),
                    new Car(NAME_B, ALWAYS_MOVE)
            );

            // when
            RacingCars racingCars = new RacingCars(cars);

            // then
            assertThat(racingCars.getCars())
                    .hasSize(2);
        }
    }

    @Nested
    @DisplayName("기능 검증")
    class BehaviorTest {

        @Test
        @DisplayName("moveAll() 호출 시 모든 자동차가 한 칸 이동해야 한다")
        void shouldMoveAllCarsForwardOnceWhenMoveAllIsCalled() {
            // given
            List<Car> cars = List.of(
                    new Car(NAME_A, ALWAYS_MOVE),
                    new Car(NAME_B, ALWAYS_MOVE)
            );
            RacingCars racingCars = new RacingCars(cars);

            // when
            racingCars.moveAll();

            // then
            assertThat(racingCars.getCars())
                    .allSatisfy(car ->
                            assertThat(car.getDistance())
                                    .isEqualTo(1)
                    );
        }

        @Test
        @DisplayName("findWinners()는 가장 멀리 간 자동차의 이름을 반환")
        void shouldFindWinnersCorrectly() {
            // given
            List<Car> cars = List.of(
                    new Car(NAME_A, ALWAYS_MOVE),
                    new Car(NAME_B, NEVER_MOVE)
            );
            RacingCars racingCars = new RacingCars(cars);

            // when
            racingCars.moveAll();

            // then
            assertThat(racingCars.findWinners())
                    .containsExactly(NAME_A);
        }

        @Test
        @DisplayName("동점자가 존재하면 모두 우승자에 포함")
        void shouldIncludeAllWinnersWhenTied() {
            // given
            List<Car> cars = List.of(
                    new Car(NAME_A, ALWAYS_MOVE),
                    new Car(NAME_B, ALWAYS_MOVE),
                    new Car(NAME_C, NEVER_MOVE)
            );
            RacingCars racingCars = new RacingCars(cars);

            // when
            racingCars.moveAll();

            // then
            assertThat(racingCars.findWinners())
                    .containsExactlyInAnyOrder(NAME_A, NAME_B)
                    .doesNotContain(NAME_C);
        }
    }
}
