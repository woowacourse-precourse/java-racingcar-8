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

class CarFactoryTest {

    @Nested
    class CarFactory는 {

        @Test
        void createCars는_자동차_이름_문자열을_자동차_객체_리스트로_반환한다() {
            //given
            String carNamesInput = "Ray,Kupe,Mini,Audi";

            //when
            List<Car> cars = CarFactory.createCars(carNamesInput);

            //then
            assertThat(cars).isNotNull().hasSize(4);
            assertThat(cars).allSatisfy(car -> {
                assertThat(car).isInstanceOf(Car.class);
            });
            assertThat(cars).extracting(Car::getName).containsExactlyInAnyOrder("Ray", "Kupe", "Mini", "Audi");
        }

        @ParameterizedTest
        @MethodSource("provideInvalidInput")
        void 입력값이_null이거나_빈_문자열일_경우_예외가_발생한다(String input) {
            //expected
            Assertions.assertThrows(IllegalArgumentException.class, () -> CarFactory.createCars(input));
        }

        private static Stream<Arguments> provideInvalidInput() {
            return Stream.of(
                    Arguments.of((String) null),
                    Arguments.of(""),
                    Arguments.of(" ")
            );
        }
    }
}