package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.constants.GameConstants;

class CarTest {

    @Nested
    @DisplayName("자동차 생성 테스트")
    class Create {

        @DisplayName("1~5자 이름으로 자동차 객체를 생성한다")
        @Test
        void shouldCreateCar_whenValidNameLength() {
            // given
            String validName = "car";
            Car car = Car.create(validName);

            // when & then
            assertThat(car.getName()).isEqualTo(validName);
        }
    }

    @Nested
    @DisplayName("자동차 이동 테스트")
    class AttemptMove {

        @DisplayName("난수가 MOVE_THRESHOLD 이상이면 1칸 이동한다")
        @Test
        void shouldMove_whenRandomNumberIsGreaterThanOrEqualToMoveThreshold() {
            // given
            String validName = "car";
            Car car = Car.create(validName);
            int before = car.getDistance();

            // when
            car.attemptMove(GameConstants.MOVE_THRESHOLD);

            // then
            assertThat(car.getDistance()).isEqualTo(before + 1);
        }

        @DisplayName("난수가 MOVE_THRESHOLD 미만이면 이동하지 않는다")
        @Test
        void shouldNotMove_whenRandomNumberIsLessThanMoveThreshold() {
            // given
            String validName = "car";
            Car car = Car.create(validName);
            int before = car.getDistance();
            int randomNumber = GameConstants.MOVE_THRESHOLD - 1;

            // when
            car.attemptMove(randomNumber);

            // then
            assertThat(car.getDistance()).isEqualTo(before);
        }

        @DisplayName("난수가 0~9 범위를 벗어나면 예외를 던진다")
        @Test
        void shouldThrowException_whenRandomNumberOutOfRange() {
            // given
            String validName = "car";
            Car car = Car.create(validName);
            int invalidRandomNumber = -1;

            // when & then
            assertThatThrownBy(() -> car.attemptMove(invalidRandomNumber))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("난수는 0 이상 9 이하");
        }
    }
}
