package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("자동차(Car) 도메인 테스트")
class CarTest {

    @Nested
    @DisplayName("move() 메서드는")
    class Describe_move {

        @Test
        @DisplayName("랜덤값이 4 이상일 때 자동차가 전진한다.")
        void it_moves_forward_when_random_number_is_greater_or_equal_than_4() {
            // Given
            Car car = new Car("pobi");

            // When
            car.move(4);

            // Then
            assertThat(car.getPosition()).isEqualTo(1);
        }

        @Test
        @DisplayName("랜덤값이 3 이하일 때 자동차가 멈춘다.")
        void it_does_not_move_when_random_number_is_less_than_4() {
            // Given
            Car car = new Car("pobi");

            // When
            car.move(3);

            // Then
            assertThat(car.getPosition()).isZero();
        }
    }

    @Nested
    @DisplayName("toString() 메서드는")
    class Describe_toString {

        @Test
        @DisplayName("자동차 이름과 현재 이동 상태를 '-' 문자로 표현한다.")
        void it_returns_name_and_dashes_based_on_position() {
            // Given
            Car car = new Car("pobi");

            // When
            car.move(4);
            car.move(9);

            // Then
            assertThat(car.toString()).isEqualTo("pobi : --");
        }
    }
}
