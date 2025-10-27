package racingcar;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class RacingTest {

    @Nested
    class Racing은 {

        @Test
        void 올바른_인자가_들어오면_객체가_생성된다() {
            //given
            List<Car> cars = List.of(Car.create("Ray1"), Car.create("Ray2"));
            int moveTimes = 4;

            //when
            Racing racing = Racing.create(cars, moveTimes);

            //then
            assertThat(racing.getCars()).isEqualTo(cars);
            assertThat(racing.getMoveTimes()).isEqualTo(moveTimes);
        }

        @ParameterizedTest
        @MethodSource("provideInvalidFactor")
        void 같은_자동차_이름이_2개_이상_존재하거나_레이싱_이동_횟수가_음의_정수면_예외가_발생한다(List<Car> cars, int moveTimes) {
            //expected
            Assertions.assertThrows(IllegalArgumentException.class, () -> Racing.create(cars, moveTimes));
        }

        private static Stream<Arguments> provideInvalidFactor() {
            return Stream.of(
                    Arguments.of(List.of(Car.create("Ray"), Car.create("Ray")), 4),
                    Arguments.of(List.of(Car.create("Ray1"), Car.create("Ray2")), -1),
                    Arguments.of(List.of(Car.create("Ray"), Car.create("Ray")), -1)
            );
        }
    }

}