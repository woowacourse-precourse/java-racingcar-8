package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("자동차 테스트")
class CarTest {

    @Nested
    @DisplayName("자동차 전진 테스트")
    class MoveTest {

        private Car car;

        @BeforeEach
        void setUp() {
            car = Car.of(CarName.of("pobi"));
        }

        @ParameterizedTest
        @ValueSource(ints = {4, 9})
        void 입력된_값이_4_이상이면_전진한다(int number) {
            // arrange
            Car untouched = Car.of(CarName.of("jun"));

            // act
            car.move(number);

            // assert
            assertThat(car.compareTo(untouched)).isGreaterThan(0);
        }

        @ParameterizedTest
        @ValueSource(ints = {1, 3})
        void 입력된_값이_4_미만이면_전진하지_않는다(int number) {
            // arrange
            Car untouched = Car.of(CarName.of("jun"));

            // act
            car.move(number);

            // assert
            assertThat(car.compareTo(untouched)).isZero();
        }
    }

    @Nested
    @DisplayName("자동차 위치 비교 테스트")
    class PositionTest {

        private Car pobi;
        private Car jun;
        private Car woni;

        @BeforeEach
        void setUp() {
            pobi = Car.of(CarName.of("pobi"));
            jun = Car.of(CarName.of("jun"));
            woni = Car.of(CarName.of("woni"));
        }

        @Test
        void 더_멀리_간_자동차가_compareTo에서_더_크다() {
            // act
            moveNTimes(pobi, 2);
            moveNTimes(jun, 1);

            // assert
            assertThat(pobi.compareTo(jun)).isGreaterThan(0);
        }

        @Test
        void 덜_간_자동차는_compareTo에서_더_작다() {
            // act
            moveNTimes(pobi, 1);
            moveNTimes(jun, 3);

            // assert
            assertThat(pobi.compareTo(jun)).isLessThan(0);
        }

        @Test
        void 같은_위치면_compareTo가_0이다() {
            // act
            moveNTimes(pobi, 2);
            moveNTimes(jun, 2);

            // assert
            assertThat(pobi.compareTo(jun)).isZero();
        }

        @Test
        void 정렬하면_가장_적게_간_자동차가_리스트_앞에_온다() {
            // arrange
            moveNTimes(pobi, 2);
            moveNTimes(jun, 1);
            moveNTimes(woni, 3);

            List<Car> cars = new ArrayList<>();
            cars.add(pobi);
            cars.add(jun);
            cars.add(woni);

            // act
            cars.sort(null);

            // assert
            assertThat(cars.get(0)).isEqualTo(jun);
            assertThat(cars.get(1)).isEqualTo(pobi);
            assertThat(cars.get(2)).isEqualTo(woni);
        }

        private void moveNTimes(Car car, int times) {
            for (int i = 0; i < times; i++) {
                car.move(9);
            }
        }
    }

    @Nested
    @DisplayName("동등성 테스트")
    class EqualityTest {

        @Test
        void 같은_이름이면_equals가_true다() {
            // arrange
            Car a = Car.of(CarName.of("pobi"));
            Car b = Car.of(CarName.of("pobi"));

            // assert
            assertThat(a).isEqualTo(b);
            assertThat(a.hashCode()).isEqualTo(b.hashCode());
        }

        @Test
        void 다른_이름이면_equals가_false다() {
            // arrange
            Car a = Car.of(CarName.of("pobi"));
            Car b = Car.of(CarName.of("woni"));

            // assert
            assertThat(a).isNotEqualTo(b);
        }
    }
}
