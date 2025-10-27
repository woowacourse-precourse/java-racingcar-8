package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import racingcar.global.exception.UserInputException;
import racingcar.global.util.InputParser;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class InputParserTest {

    @Nested
    @DisplayName("자동차 이름 파싱 테스트")
    class CarNameParsingTest {
        private static Stream<Arguments> provideCarNameInput() {
            return Stream.of(
                    Arguments.of("pobi,woni,jun", List.of("pobi", "woni", "jun")),
                    Arguments.of("pobi,", List.of("pobi")),
                    Arguments.of("pobi", List.of("pobi")),
                    Arguments.of("pobi.woni", List.of("pobi.woni"))
            );
        }

        @ParameterizedTest
        @MethodSource("provideCarNameInput")
        @DisplayName("쉼표를 기준으로 문자열을 분리하여 자동차 이름을 반환한다.")
        void parseCarNames(String carNameInput, List<String> expectedCarNames) {
            // when
            List<String> carNames = InputParser.parseCarNames(carNameInput);

            // then
            assertThat(carNames).isEqualTo(expectedCarNames);
        }

        @Test
        @DisplayName("입력 문자열이 공백이거나 빈 문자열이면 예외가 발생한다.")
        void parseBlankInput() {
            // given
            String emptyInput = "";
            String blankInput = " ";

            // when, then
            assertThrows(UserInputException.class, () -> InputParser.parseCarNames(emptyInput));
            assertThrows(UserInputException.class, () -> InputParser.parseCarNames(blankInput));
        }
    }

    @Nested
    @DisplayName("시도 횟수 파싱 테스트")
    class TryCountParsingTest {
        @Test
        @DisplayName("문자열로부터 시도 횟수를 생성한다.")
        void parseTryCount() {
            // given
            String input = "3";

            // when
            int tryCount = InputParser.parseTryCount(input);

            // then
            assertThat(tryCount).isEqualTo(3);
        }

        @Test
        @DisplayName("입력 문자열이 공백이거나 빈 문자열이면 예외가 발생한다.")
        void parseBlankInput() {
            // given
            String emptyInput = "";
            String blankInput = " ";

            // when, then
            assertThrows(UserInputException.class, () -> InputParser.parseTryCount(emptyInput));
            assertThrows(UserInputException.class, () -> InputParser.parseTryCount(blankInput));
        }

        @Test
        @DisplayName("숫자로 변환이 불가능한 값을 입력한 경우, 예외가 발생한다.")
        void parseInvalidNumberFormat() {
            // given
            String notNumberFormatInput = "!3";

            // when
            assertThrows(UserInputException.class, () -> InputParser.parseTryCount(notNumberFormatInput));
        }

        @Test
        @DisplayName("음수 또는 소수를 입력한 경우, 예외가 발생한다.")
        void parseNegativeOrDecimalInput() {
            // given
            String decimalInput = "3.5";
            String negativeInput = "-3";

            // when
            assertThrows(UserInputException.class, () -> InputParser.parseTryCount(decimalInput));
            assertThrows(UserInputException.class, () -> InputParser.parseTryCount(negativeInput));
        }
    }
}
