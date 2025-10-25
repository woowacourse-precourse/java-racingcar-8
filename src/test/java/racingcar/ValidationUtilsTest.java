package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;
import racingcar.support.ErrorMessage;
import racingcar.support.ValidationUtils;

import static org.assertj.core.api.Assertions.*;

class ValidationUtilsTest {

    @Nested
    @DisplayName("자동차 이름 목록 파싱 & 검증")
    class CarNamesValidationTest {

        // 정상 테스트
        @Test
        @DisplayName("쉼표로 구분된 여러 이름을 정상적으로 파싱한다")
        void parse_validMultipleNames_returnsList() {
            String input = "pobi,woni,jun";

            List<String> names = ValidationUtils.parseAndValidateNames(input);

            assertThat(names).containsExactly("pobi", "woni", "jun");
        }

        @Test
        @DisplayName("이름에 공백이 포함된 것은 허용하지만 그대로 유지된다 (trim 하지 않음)")
        void parse_keepSpacesInsideName() {
            String input = "po bi,we we";

            List<String> names = ValidationUtils.parseAndValidateNames(input);

            assertThat(names).containsExactly("po bi", "we we");
        }

        // 예외 테스트
        @Test
        @DisplayName("이름이 한 개만 존재하면 예외를 던진다")
        void parse_singleName_throws() {
            String input = "pobi";

            assertThatThrownBy(() -> ValidationUtils.parseAndValidateNames(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.CAR_NAME_MINIMUM_COUNT);
        }

        @Test
        @DisplayName("각 이름은 길이 1~5자여야 한다 (6자 이상이면 예외)")
        void parse_tooLongName_throws() {
            String input = "pobiii,woni"; // "pobiii" = 6글자

            assertThatThrownBy(() -> ValidationUtils.parseAndValidateNames(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.CAR_NAME_TOO_LONG);
        }

        @Test
        @DisplayName("공백 문자만으로 이루어진 이름은 예외를 던진다 (예: '   ,pobi')")
        void parse_whitespaceOnlyName_throws() {
            String input = "   ,pobi";

            assertThatThrownBy(() -> ValidationUtils.parseAndValidateNames(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.CAR_NAME_ONLY_WHITESPACE);
        }

        @Test
        @DisplayName("빈 문자열 이름(예: ',pobi'에서 첫 이름이 빈 경우)은 예외를 던진다")
        void parse_emptyName_throws() {
            String input = ",pobi";

            assertThatThrownBy(() -> ValidationUtils.parseAndValidateNames(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.CAR_NAME_EMPTY);
        }

        @Test
        @DisplayName("중복된 이름이 있으면 예외를 던진다")
        void parse_duplicateNames_throws() {
            String input = "pobi,pobi,jun";

            assertThatThrownBy(() -> ValidationUtils.parseAndValidateNames(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.CAR_NAME_DUPLICATED);
        }
    }

    @Nested
    @DisplayName("시도 횟수 파싱 & 검증")
    class AttemptCountValidationTest {

        @Test
        @DisplayName("정상적인 정수 문자열은 int로 반환된다")
        void parse_validNumber_returnsInt() {
            // given
            String input = "5";

            // when
            int attemptCount = ValidationUtils.parseAndValidateAttemptCount(input);

            // then
            assertThat(attemptCount).isEqualTo(5);
        }

        @Test
        @DisplayName("0 이하인 값이면 예외를 던진다 (예: 0, -3)")
        void parse_notPositive_throws() {
            // given
            String input0 = "0";
            String inputNegative = "-3";

            // expect
            assertThatThrownBy(() -> ValidationUtils.parseAndValidateAttemptCount(input0))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ATTEMPT_NOT_POSITIVE);

            assertThatThrownBy(() -> ValidationUtils.parseAndValidateAttemptCount(inputNegative))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ATTEMPT_NOT_POSITIVE);
        }

        @Test
        @DisplayName("정수가 아닌 값이면 예외를 던진다 (예: abc, 1.5)")
        void parse_notInteger_throws() {
            // given
            String input1 = "abc";
            String input2 = "1.5";

            // expect
            assertThatThrownBy(() -> ValidationUtils.parseAndValidateAttemptCount(input1))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ATTEMPT_NOT_A_NUMBER);

            assertThatThrownBy(() -> ValidationUtils.parseAndValidateAttemptCount(input2))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ATTEMPT_NOT_A_NUMBER);
        }
    }
}
