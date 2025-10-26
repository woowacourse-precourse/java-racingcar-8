package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_EMPTY;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_TOO_LONG;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("자동차 테스트")
public class CarTest {

    @Nested
    @DisplayName("자동차 이름 테스트")
    class NameTest {

        @ParameterizedTest
        @ValueSource(strings = {"", "   "})
        void 이름이_빈_문자열_또는_공백으로만_이루어진_경우_예외가_발생한다(String input) {
            // act & assert
            assertThatThrownBy(() -> Car.of(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(INVALID_CAR_NAME_EMPTY.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {" strawberry", "pineapple"})
        void 이름이_5자를_초과한_경우_예외가_발생한다(String input) {
            // act & assert
            assertThatThrownBy(() -> Car.of(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(INVALID_CAR_NAME_TOO_LONG.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {"extra    ", "pobi", " woni ", "jun"})
        void 이름이_유효하면_예외가_발생하지_않는다(String input) {
            // act & assert
            assertThatCode(() -> Car.of(input))
                    .doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("자동차 전진 테스트")
    class MoveTest {

        private Car car;

        @BeforeEach
        void setUp() {
            car = Car.of("pobi");
        }

        @ParameterizedTest
        @ValueSource(ints = {4, 9})
        void 입력된_값이_4_이상이면_전진한다(int number) {
            // act
            car.move(number);
            String result = car.toString();
            long hyphenCount = result.chars()
                    .filter(ch -> ch == '-')
                    .count();

            // assert
            assertThat(hyphenCount).isEqualTo(1);
        }

        @ParameterizedTest
        @ValueSource(ints = {1, 3})
        void 입력된_값이_4_미만이면_전진하지_않는다(int number) {
            // act
            car.move(number);
            String result = car.toString();
            long hyphenCount = result.chars()
                    .filter(ch -> ch == '-')
                    .count();

            // assert
            assertThat(hyphenCount).isEqualTo(0);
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
            pobi = Car.of("pobi");
            jun = Car.of("jun");
            woni = Car.of("woni");
        }

        @Test
        @DisplayName("더 많이 전진한 자동차가 앞에 온다")
        void 더_멀리_간_자동차가_앞에_온다() {
            // act
            moveNTimes(pobi, 2);
            moveNTimes(jun, 1);

            // assert
            assertThat(pobi.compareTo(jun)).isLessThan(0);
        }

        @Test
        @DisplayName("덜 전진한 자동차는 뒤에 온다")
        void 덜_간_자동차는_뒤에_온다() {
            // act
            moveNTimes(pobi, 1);
            moveNTimes(jun, 3);

            // assert
            assertThat(pobi.compareTo(jun)).isGreaterThan(0);
        }

        @Test
        @DisplayName("전진 횟수가 같으면 두 자동차는 동일한 순위를 가진다")
        void 같은_위치면_compareTo가_0이다() {
            // act
            moveNTimes(pobi, 2);
            moveNTimes(jun, 2);

            // assert
            assertThat(pobi.compareTo(jun)).isZero();
            assertThat(jun.compareTo(pobi)).isZero();
        }

        @Test
        @DisplayName("여러 자동차를 정렬하면 더 멀리 간 자동차가 먼저 온다")
        void 정렬하면_가장_멀리_간_자동차가_먼저_온다() {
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
            assertThat(cars.get(0)).isEqualTo(woni);
            assertThat(cars.get(1)).isEqualTo(pobi);
            assertThat(cars.get(2)).isEqualTo(jun);
        }

        private void moveNTimes(Car car, int times){
            for (int i = 0; i < times; i++){
                car.move(9);
            }
        }
    }
}
