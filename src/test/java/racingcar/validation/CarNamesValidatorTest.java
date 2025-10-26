package racingcar.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarNamesValidatorTest {

    @Test
    @DisplayName("자동차 이름이 5자 이하일 때 검증을 통과한다")
    void validateCarNames_ValidLength() {
        // given
        List<String> carNames = List.of("abcde", "woni", "fghij");

        // when & then
        CarNamesValidator.validateCarNames(carNames);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abcdef", "verylongname", "thisnameistoolong"})
    @DisplayName("자동차 이름이 5자를 초과하면 IllegalArgumentException이 발생한다")
    void validateCarNames_InvalidLength(String invalidName) {
        // given
        List<String> carNames = List.of(invalidName);

        // when & then
        assertThatThrownBy(() -> CarNamesValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }

    @Test
    @DisplayName("자동차 이름이 비어있으면 IllegalArgumentException이 발생한다")
    void validateCarNames_EmptyName() {
        // given
        List<String> carNames = List.of("");

        // when & then
        assertThatThrownBy(() -> CarNamesValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 이름이 공백만 있으면 IllegalArgumentException이 발생한다")
    void validateCarNames_BlankName() {
        // given
        List<String> carNames = List.of("   ");

        // when & then
        assertThatThrownBy(() -> CarNamesValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 이름 리스트가 비어있으면 IllegalArgumentException이 발생한다")
    void validateCarNames_EmptyList() {
        // given
        List<String> carNames = List.of();

        // when & then
        assertThatThrownBy(() -> CarNamesValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 최소 1개 이상이어야 합니다.");
    }

    @Test
    @DisplayName("여러 자동차 이름 중 하나라도 잘못되면 IllegalArgumentException이 발생한다")
    void validateCarNames_MixedValidAndInvalid() {
        // given
        List<String> carNames = List.of("pobi", "verylongname", "jun");

        // when & then
        assertThatThrownBy(() -> CarNamesValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }

    @Test
    @DisplayName("자동차 이름이 null이면 IllegalArgumentException이 발생한다")
    void validateCarNames_NullName() {
        // given
        List<String> carNames = new ArrayList<>();
        carNames.add("pobi");
        carNames.add(null);
        carNames.add("jun");

        // when & then
        assertThatThrownBy(() -> CarNamesValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 null일 수 없습니다.");
    }
}
