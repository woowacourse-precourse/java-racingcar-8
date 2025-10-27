package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("WinnerCalculator 도메인 테스트")
class WinnerCalculatorTest {

    @Nested
    @DisplayName("findWinners() 메서드는")
    class Describe_findWinners {

        @Test
        @DisplayName("가장 멀리 간 자동차의 이름을 반환한다.")
        void it_returns_name_of_the_car_with_max_position() {
            // Given
            Car pobi = new Car("pobi");
            Car jun = new Car("jun");
            pobi.move(4); // 1칸 이동
            pobi.move(4); // 2칸 이동
            jun.move(4);  // 1칸 이동

            List<Car> cars = List.of(pobi, jun);

            // When
            List<String> winners = WinnerCalculator.findWinners(cars);

            // Then
            assertThat(winners).containsExactly("pobi");
        }

        @Test
        @DisplayName("공동 우승자가 있을 경우 모두 반환한다.")
        void it_returns_all_cars_if_multiple_have_max_position() {
            // Given
            Car pobi = new Car("pobi");
            Car jun = new Car("jun");
            pobi.move(4);
            jun.move(4);

            List<Car> cars = List.of(pobi, jun);

            // When
            List<String> winners = WinnerCalculator.findWinners(cars);

            // Then
            assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
        }

        @Test
        @DisplayName("모든 자동차가 이동하지 않았다면 모두 공동 우승자이다.")
        void it_returns_all_cars_if_no_one_moved() {
            // Given
            Car pobi = new Car("pobi");
            Car jun = new Car("jun");

            List<Car> cars = List.of(pobi, jun);

            // When
            List<String> winners = WinnerCalculator.findWinners(cars);

            // Then
            assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
        }
    }
}
