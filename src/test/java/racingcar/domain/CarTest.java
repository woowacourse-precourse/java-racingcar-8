package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_EMPTY;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_TOO_LONG;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("자동차 테스트")
public class CarTest {

    @Nested
    @DisplayName("자동차 이름 테스트")
    class NameTest{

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
    class MoveTest{

        private Car car;

        @BeforeEach
        void setUp() {
            car = Car.of("pobi");
        }

        @ParameterizedTest
        @ValueSource(ints = {4, 9})
        void 입력된_값이_4_이상이면_전진한다(int number){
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
        void 입력된_값이_4_미만이면_전진하지_않는다(int number){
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
}
