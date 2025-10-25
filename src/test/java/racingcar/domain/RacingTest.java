package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.util.NumberGenerator;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Racing 도메인 테스트")
class RacingTest {

    // Stub NumberGenerator (항상 같은 값 반환)
    static class FakeNumberGenerator implements NumberGenerator {
        private final int value;

        FakeNumberGenerator(int value) {
            this.value = value;
        }

        @Override
        public int generate() {
            return value;
        }
    }

    @Nested
    @DisplayName("race() 메서드는")
    class Describe_race {

        @Test
        @DisplayName("시도 횟수만큼 모든 자동차를 이동시킨다.")
        void it_moves_all_cars_for_given_try_count() {
            // Given
            List<String> names = List.of("pobi", "woni");
            Racing racing = new Racing(names, new FakeNumberGenerator(5)); // 항상 전진

            // When
            racing.race(3);

            // Then
            List<Car> cars = racing.getCars();
            assertThat(cars).hasSize(2);
            assertThat(cars)
                    .allSatisfy(car -> assertThat(car.getPosition()).isEqualTo(3));
        }

        @Test
        @DisplayName("랜덤값이 4 미만이면 자동차는 이동하지 않는다.")
        void it_does_not_move_when_number_less_than_4() {
            // Given
            List<String> names = List.of("pobi", "woni", "jun");
            Racing racing = new Racing(names, new FakeNumberGenerator(2)); // 항상 멈춤

            // When
            racing.race(5);

            // Then
            List<Car> cars = racing.getCars();
            assertThat(cars)
                    .allSatisfy(car -> assertThat(car.getPosition()).isZero());
        }

        @Test
        @DisplayName("시도 횟수가 0이면 자동차는 전혀 이동하지 않는다.")
        void it_does_not_move_when_try_count_is_zero() {
            // Given
            List<String> names = List.of("pobi", "woni");
            Racing racing = new Racing(names, new FakeNumberGenerator(9));

            // When
            racing.race(0);

            // Then
            assertThat(racing.getCars())
                    .allSatisfy(car -> assertThat(car.getPosition()).isZero());
        }
    }

    @Nested
    @DisplayName("getCars() 메서드는")
    class Describe_getCars {

        @Test
        @DisplayName("자동차 리스트를 복사하여 반환한다.")
        void it_returns_defensive_copy_of_cars() {
            // Given
            List<String> names = List.of("pobi");
            Racing racing = new Racing(names, new FakeNumberGenerator(9));

            // When
            List<Car> first = racing.getCars();
            List<Car> second = racing.getCars();

            // Then
            assertThat(first).isNotSameAs(second); // 참조가 다름 (방어적 복사)
            assertThat(first.get(0).getName()).isEqualTo("pobi");
        }
    }
}
