package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_EMPTY;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_TOO_LONG;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("자동차 이름 테스트")
class CarNameTest {

    @Nested
    @DisplayName("생성 검증")
    class CreateTest {

        @ParameterizedTest
        @ValueSource(strings = {"", "   "})
        void 이름이_빈_문자열_또는_공백으로만_이루어진_경우_예외가_발생한다(String input) {
            // act & assert
            assertThatThrownBy(() -> CarName.of(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(INVALID_CAR_NAME_EMPTY.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {" strawberry", "pineapple"})
        void 이름이_5자를_초과한_경우_예외가_발생한다(String input) {
            // act & assert
            assertThatThrownBy(() -> CarName.of(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(INVALID_CAR_NAME_TOO_LONG.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {"extra    ", "pobi", " woni ", "jun"})
        void 이름이_유효하면_예외가_발생하지_않는다(String input) {
            // act & assert
            assertThatCode(() -> CarName.of(input))
                    .doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("동등성 테스트")
    class EqualityTest {

        @ParameterizedTest
        @ValueSource(strings = {"pobi", " woni ", "jun"})
        void 같은_문자열에서_생성된_CarName은_equals와_hashCode가_같다(String raw) {
            // arrange
            CarName a = CarName.of(raw);
            CarName b = CarName.of(raw);

            // assert
            assertThat(a).isEqualTo(b);
            assertThat(a.hashCode()).isEqualTo(b.hashCode());
        }
    }
}
