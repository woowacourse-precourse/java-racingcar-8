package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class NameRuleTest {
    @Test
    @DisplayName("기본 NameRule은 최대 길이가 5로 생성된다")
    void ofDefault_CreatesNameRuleWithMaxLengthFive() {
        // when
        NameRule nameRule = NameRule.ofDefault();

        // then
        assertThat(nameRule).isNotNull();

        // 길이가 5인 이름은 예외가 발생하지 않아야 함
        nameRule.validate("12345");

        // 길이가 6인 이름은 예외가 발생해야 함
        assertThatThrownBy(() -> nameRule.validate("123456"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 최대 5자여야 합니다.");
    }

    @Test
    @DisplayName("지정한 최대 길이로 NameRule을 생성할 수 있다")
    void of_CreatesNameRuleWithSpecifiedMaxLength() {
        // when
        NameRule nameRule = NameRule.of(3);

        // then
        assertThat(nameRule).isNotNull();

        // 길이가 3인 이름은 예외가 발생하지 않아야 함
        nameRule.validate("123");

        // 길이가 4인 이름은 예외가 발생해야 함
        assertThatThrownBy(() -> nameRule.validate("1234"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 최대 3자여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  "})
    @DisplayName("이름이 비어있거나 공백만 있으면 예외가 발생한다")
    void validate_ThrowsExceptionForBlankName(String blankName) {
        // given
        NameRule nameRule = NameRule.ofDefault();

        // when & then
        assertThatThrownBy(() -> nameRule.validate(blankName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 빈값일 수 없습니다.");
    }

    @Test
    @DisplayName("이름이 null이면 예외가 발생한다")
    void validate_ThrowsExceptionForNullName() {
        // given
        NameRule nameRule = NameRule.ofDefault();

        // when & then
        assertThatThrownBy(() -> nameRule.validate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 빈값일 수 없습니다.");
    }

    @Test
    @DisplayName("최대 길이보다 긴 이름은 예외가 발생한다")
    void validate_ThrowsExceptionForTooLongName() {
        // given
        NameRule nameRule = NameRule.of(3);

        // when & then
        assertThatThrownBy(() -> nameRule.validate("1234"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 최대 3자여야 합니다.");
    }

    @Test
    @DisplayName("유효한 이름은 예외가 발생하지 않는다")
    void validate_DoesNotThrowExceptionForValidName() {
        // given
        NameRule nameRule = NameRule.of(5);

        // when & then - 예외가 발생하지 않아야 함
        nameRule.validate("12345");
        nameRule.validate("1");
        nameRule.validate("가나다");
    }
}