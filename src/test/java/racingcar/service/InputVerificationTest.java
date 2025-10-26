package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class InputVerificationTest {

    @Test
    @DisplayName("자동차 이름 목록이 유효할 때 예외가 발생하지 않는다")
    void validInput_shouldNotThrowException() {
        List<String> input = List.of("pobi", "crong", "honux");
        assertThatCode(() -> InputCarNamesVerification.inputCarsNameAllVerification(input))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("입력값이 비어 있으면 예외 발생")
    void emptyInput_shouldThrowException() {
        List<String> input = List.of();
        assertThatThrownBy(() -> InputCarNamesVerification.inputCarsNameAllVerification(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차를 입력하지 않았습니다");
    }

    @Test
    @DisplayName("자동차 이름이 공백일 때 예외 발생")
    void blankName_shouldThrowException() {
        List<String> input = List.of("pobi", " ", "crong");
        assertThatThrownBy(() -> InputCarNamesVerification.inputCarsNameAllVerification(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름이 없는 자동차가 있습니다");
    }

    @Test
    @DisplayName("자동차 이름이 중복될 때 예외 발생")
    void duplicateName_shouldThrowException() {
        List<String> input = List.of("pobi", "crong", "pobi");
        assertThatThrownBy(() -> InputCarNamesVerification.inputCarsNameAllVerification(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복된 자동차 이름이 있습니다");
    }

    @Test
    @DisplayName("자동차 이름이 5글자를 초과할 때 예외 발생")
    void nameLongerThanFive_shouldThrowException() {
        List<String> input = List.of("pobi123", "crong");
        assertThatThrownBy(() -> InputCarNamesVerification.inputCarsNameAllVerification(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차의 이름은 5글자 이상입니다");
    }
}