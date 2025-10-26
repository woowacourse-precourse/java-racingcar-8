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
}
