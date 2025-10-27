package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class RacingCarTest {

    @Nested
    @DisplayName("생성자 테스트")
    class ConstructorTest {
        @Test
        @DisplayName("유효한 이름을 주어야 자동차를 생성한다.")
        void shouldReturnRacingCarWhenValidNameGive() {
            // given
            RacingCar car = new RacingCar("Haas");

            // when
            // then
            assertThat(car.getCarName()).isEqualTo("Haas");
            assertThat(car.getPosition()).isEqualTo(0);
        }

        @Test
        @DisplayName("빈 문자 이름을 줄때 예외가 터진다.")
        void shouldThrowErrorWhenBlankNameGive() {
            // given
            // when
            // then
            assertThatThrownBy(() -> new RacingCar("  "))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("이름이 비었습니다.");
        }

        @Test
        @DisplayName("5글자를 초과한 이름은 예외가 터진다.")
        void shouldThrowExceptionWhenNameLengthExceedsFive() {
            // given
            // when
            // then
            assertThatThrownBy(() -> new RacingCar("Mclaren"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("이름의 길이는 5글자 이하여야 합니다.");
        }
    }

    @Nested
    @DisplayName("움직임 테스트")
    class MoveTest {
        @Test
        @DisplayName("move 메소드 호출시 position이 1 증가한다.")
        void shouldIncreasePositionWhenMove() {
            // given
            RacingCar car = new RacingCar("Haas");

            // when
            car.move();

            // then
            assertThat(car.getPosition()).isEqualTo(1);
        }

        @Test
        @DisplayName("canMove 메소드 호출 시 boolean 값을 반환한다.")
        void shouldReturnBooleanValueWhenCanMoveMethodCalled() {
            // given
            RacingCar car = new RacingCar("Haas");
            // when
            boolean result = car.canMove();
            // then
            assertThat(result).isInstanceOf(Boolean.class);
        }
    }

    @Nested
    @DisplayName("toString Test")
    class toStringTest {
        @Test
        @DisplayName("toString 호출 시 알맞은 문장열이 반환된다.")
        void shouldReturnCorrectlyStringFormatWhenToStringMethodCalled() {
            // given
            RacingCar car = new RacingCar("Haas");

            // when
            car.move();
            car.move();

            // then
            assertThat(car.toString()).isEqualTo("Haas : --");
        }
    }
}
