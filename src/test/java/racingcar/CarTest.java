package racingcar;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Nested
    class Car는 {

        @Test
        void 올바른_인자가_들어오면_객체가_생성된다() {
            //given
            String carName = "Ray";
            int defaultDistance = 0;

            //when
            Car car = Car.create(carName);

            //then
            assertThat(car.getName()).isEqualTo(carName);
            assertThat(car.getDistance()).isEqualTo(defaultDistance);
        }

        @ParameterizedTest
        @MethodSource("provideInvalidCarName")
        void 자동차_이름이_null이거나_비어있거나_5글자_이상이면_예외가_발생한다(String carName) {
            //expected
            org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> Car.create(carName));
        }

        private static Stream<Arguments> provideInvalidCarName() {
            return Stream.of(
                    Arguments.of((String) null),
                    Arguments.of(""),
                    Arguments.of(" "),
                    Arguments.of("Genesis")
            );
        }

        @Test
        void moveOneBlock은_distance를_1_증가시킨다() {
            //given
            String carName = "Ray";
            Car car = Car.create(carName);
            int defaultDistance = car.getDistance();

            //when
            car.moveOneBlock();

            //then
            assertThat(car.getDistance()).isEqualTo(defaultDistance + 1);
        }
    }
}