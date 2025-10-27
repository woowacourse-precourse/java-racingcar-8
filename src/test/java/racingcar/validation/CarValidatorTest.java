package racingcar.validation;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.message.ExceptionMessage;

public class CarValidatorTest {

    @Nested
    @DisplayName("자동차 이름 형식 검증")
    class NameValidationTest {

        @Test
        @DisplayName("모든 이름이 5자 이하이며 영숫자일 경우 통과한다")
        void validCarNames() {
            List<String> names = List.of("pobi", "woni", "jun");
            assertThatCode(() -> CarValidator.validate(names))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"abcdef", "123456"})
        @DisplayName("이름이 5자를 초과하면 예외 발생(INVALID_NAME_LENGTH)")
        void nameTooLong(String invalidName) {
            List<String> names = List.of(invalidName, "woni");
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> CarValidator.validate(names))
                    .withMessageContaining(ExceptionMessage.INVALID_NAME_LENGTH.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {"po bi", "po!bi", "@pobi", ""})
        @DisplayName("영숫자 이외에 공백, 문자가 포함되어 있으면 예외 발생(INVALID_CHARACTER)")
        void invalidCharacter(String invalidName) {
            List<String> names = List.of(invalidName, "woni");
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> CarValidator.validate(names))
                    .withMessageContaining(ExceptionMessage.INVALID_CHARACTER.getMessage());
        }

    }

    @Nested
    @DisplayName("자동차 개수 검증")
    class CarCountValidationTest {

        @Test
        @DisplayName("자동차가 2대 이상이면 통과한다")
        void validCarCount() {
            List<String> names = List.of("pobi", "woni");
            assertThatCode(() -> CarValidator.validate(names))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest(name = "[{index}] names={0}")
        @MethodSource("racingcar.validation.CarValidatorTest#invalidCarLists")
        @DisplayName("자동차가 2대 미만(0대/1대)이면 예외 발생(INSUFFICIENT_CAR_COUNT)")
        void insufficientCarCount(List<String> names) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> CarValidator.validate(names))
                    .withMessageContaining(ExceptionMessage.INSUFFICIENT_CAR_COUNT.getMessage());
        }

    }

    static Stream<List<String>> invalidCarLists() {
        return Stream.of(
                List.of(),          // 0대
                List.of("pobi") // 1대
        );
    }
}
