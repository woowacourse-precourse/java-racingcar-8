package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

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
            assertThat(cars).extracting(Car::getName).containsExactlyInAnyOrder("Ray","Kupe","Mini","Audi");
        }
    }
}