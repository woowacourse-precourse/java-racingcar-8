package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.util.NumberGenerator;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Racing 도메인 테스트")
class RacingTest {

    // FakeNumberGenerator: 항상 동일한 값을 반환하는 Stub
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
        @DisplayName("모든 자동차를 한 번씩 이동시킨다.")
        void it_moves_all_cars_once() {
            // Given
            List<String> names = List.of("pobi", "woni");
            Racing racing = new Racing(names, new FakeNumberGenerator(9)); // 항상 전진

            // When
            racing.race();

            // Then
            List<Car> cars = racing.getCars();
            assertThat(cars)
                    .allSatisfy(car -> assertThat(car.getPosition()).isEqualTo(1));
        }

        @Test
        @DisplayName("랜덤값이 4 미만이면 자동차는 이동하지 않는다.")
        void it_does_not_move_when_number_less_than_4() {
            // Given
            List<String> names = List.of("pobi", "woni", "jun");
            Racing racing = new Racing(names, new FakeNumberGenerator(2)); // 항상 멈춤

            // When
            racing.race();

            // Then
            List<Car> cars = racing.getCars();
            assertThat(cars)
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
