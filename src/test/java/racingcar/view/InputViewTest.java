package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("InputView 입력 처리 테스트")
class InputViewTest {

    @Nested
    @DisplayName("parseNames()는")
    class Describe_parseNames {

        @ParameterizedTest
        @ValueSource(strings = {"pobi,woni,jun", "pobi , woni , jun"})
        @DisplayName("쉼표로 구분된 이름을 공백 제거 후 리스트로 반환한다.")
        void it_returns_trimmed_list_of_names(String input) {
            // Given & When
            List<String> result = InputView.parseNames(input);

            // Then
            assertThat(result).containsExactly("pobi", "woni", "jun");
        }
    }

    @Nested
    @DisplayName("validateNames()는")
    class Describe_validateNames {

        @Test
        @DisplayName("유효한 이름 리스트면 예외 없이 통과한다.")
        void it_passes_when_names_are_valid() {
            // Given
            List<String> names = List.of("pobi", "woni", "jun");

            // When & Then
            assertThatCode(() -> InputView.validateNames(names))
                    .doesNotThrowAnyException();
        }

        @Test
        @DisplayName("이름이 비어있으면 예외를 던진다.")
        void it_throws_when_name_is_empty() {
            // Given
            List<String> names = List.of("pobi", "", "jun");

            // When & Then
            assertThatThrownBy(() -> InputView.validateNames(names))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("빈 문자열");
        }

        @Test
        @DisplayName("이름이 5자를 초과하면 예외를 던진다.")
        void it_throws_when_name_length_exceeds_five() {
            // Given
            List<String> names = List.of("pobi", "junwoo");

            // When & Then
            assertThatThrownBy(() -> InputView.validateNames(names))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("5자 이하");
        }

        @Test
        @DisplayName("이름이 중복되면 예외를 던진다.")
        void it_throws_when_names_are_duplicated() {
            // Given
            List<String> names = List.of("pobi", "woni", "pobi");

            // When & Then
            assertThatThrownBy(() -> InputView.validateNames(names))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("중복");
        }
    }

    @Nested
    @DisplayName("parseTryCount()는")
    class Describe_parseTryCount {

        @Test
        @DisplayName("1 이상의 숫자면 정수로 파싱한다.")
        void it_returns_integer_when_input_is_valid_number() {
            // Given
            String input = "5";

            // When
            int result = InputView.parseTryCount(input);

            // Then
            assertThat(result).isEqualTo(5);
        }

        @Test
        @DisplayName("0 이하이면 예외를 던진다.")
        void it_throws_when_number_is_zero_or_negative() {
            // Given
            String input = "0";

            // When & Then
            assertThatThrownBy(() -> InputView.parseTryCount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("1 이상의 정수");
        }

        @Test
        @DisplayName("숫자가 아니면 예외를 던진다.")
        void it_throws_when_input_is_not_number() {
            // Given
            String input = "abc";

            // When & Then
            assertThatThrownBy(() -> InputView.parseTryCount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("숫자만 입력");
        }
    }
}
