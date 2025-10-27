package racingcar.validator;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("CarNameValidator")
class CarNameValidatorTest {

    @Nested
    @DisplayName("validateAndParseCarNames method")
    class ValidateAndParseCarNamesMethodTest {

        @Test
        @DisplayName("Returns parsed names for valid input")
        void validateAndParseCarNames_shouldReturnParsedNames_forValidInput() {
            String input = "pobi,woni,jun";
            List<String> result = CarNameValidator.validateAndParseCarNames(input);

            assertThat(result).containsExactly("pobi", "woni", "jun");
        }

        @Test
        @DisplayName("Trims whitespace from names")
        void validateAndParseCarNames_shouldTrimWhitespace_fromNames() {
            String input = "pobi , woni , jun";
            List<String> result = CarNameValidator.validateAndParseCarNames(input);

            assertThat(result).containsExactly("pobi", "woni", "jun");
        }

        @Test
        @DisplayName("Throws exception for empty input")
        void validateAndParseCarNames_shouldThrowException_forEmptyInput() {
            String input = "";

            assertThatThrownBy(() -> CarNameValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
        }

        @Test
        @DisplayName("Throws exception for null input")
        void validateAndParseCarNames_shouldThrowException_forNullInput() {
            String input = null;

            assertThatThrownBy(() -> CarNameValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
        }
    }

    @Nested
    @DisplayName("Empty name validation")
    class EmptyNameValidationTest {

        @Test
        @DisplayName("Throws exception for name with only spaces")
        void validateAndParseCarNames_shouldThrowException_forNameWithOnlySpaces() {
            String input = "pobi, ,woni";

            assertThatThrownBy(() -> CarNameValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름이 비어있습니다.");
        }
    }

    @Nested
    @DisplayName("Name length validation")
    class NameLengthValidationTest {

        @Test
        @DisplayName("Accepts names exactly 5 characters long")
        void validateAndParseCarNames_shouldAcceptNames_whenNamesAreExactlyFiveChars() {
            String input = "pobi,woni,jun";
            List<String> result = CarNameValidator.validateAndParseCarNames(input);

            assertThat(result).hasSize(3);
        }

        @Test
        @DisplayName("Throws exception for names over 5 characters")
        void validateAndParseCarNames_shouldThrowException_whenNamesAreOverFiveChars() {
            String input = "pobiis,woni,jun";

            assertThatThrownBy(() -> CarNameValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다. (입력: 'pobiis')");
        }

        @Test
        @DisplayName("Throws exception for name exactly 6 characters")
        void validateAndParseCarNames_shouldThrowException_whenNameIsExactlySixChars() {
            String input = "pobiis,woni,jun";

            assertThatThrownBy(() -> CarNameValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다. (입력: 'pobiis')");
        }
    }

    @Nested
    @DisplayName("Special characters validation")
    class SpecialCharactersValidationTest {

        @Test
        @DisplayName("Accepts Korean characters")
        void validateAndParseCarNames_shouldAcceptKoreanCharacters() {
            String input = "자동차,경주";
            List<String> result = CarNameValidator.validateAndParseCarNames(input);

            assertThat(result).containsExactly("자동차", "경주");
        }

        @Test
        @DisplayName("Accepts English letters and numbers")
        void validateAndParseCarNames_shouldAcceptEnglishLettersAndNumbers() {
            String input = "car12,abc";
            List<String> result = CarNameValidator.validateAndParseCarNames(input);

            assertThat(result).containsExactly("car12", "abc");
        }

        @Test
        @DisplayName("Throws exception for special characters")
        void validateAndParseCarNames_shouldThrowException_forSpecialCharacters() {
            String input = "pobi!,woni@,jun#";

            assertThatThrownBy(() -> CarNameValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("허용되지 않는 문자가 포함");
        }
    }

    @Nested
    @DisplayName("Duplicate names validation")
    class DuplicateNamesValidationTest {

        @Test
        @DisplayName("Throws exception for duplicate names")
        void validateAndParseCarNames_shouldThrowException_forDuplicateNames() {
            String input = "pobi,pobi,woni";

            assertThatThrownBy(() -> CarNameValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("중복된 자동차 이름이 있습니다. (입력: 'pobi, pobi, woni')");
        }

        @Test
        @DisplayName("Throws exception for multiple duplicate names")
        void validateAndParseCarNames_shouldThrowException_forMultipleDuplicates() {
            String input = "pobi,woni,pobi,jun,woni";

            assertThatThrownBy(() -> CarNameValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("중복된 자동차 이름이 있습니다. (입력: 'pobi, woni, pobi, jun, woni')");
        }
    }
}