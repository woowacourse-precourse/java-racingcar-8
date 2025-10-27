package racingcar.util;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ValidateUtilsTest {

    @Test
    @DisplayName("빈 목록 예외 테스트")
    void emptyNameListTest() {
        assertThatThrownBy(() -> ValidateUtils.validateCarNames(List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("공백이름 예외 테스트")
    void blankNameTest() {
        assertThatThrownBy(() -> ValidateUtils.validateCarNames(List.of("pobi", "")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("차 이름 5글자 초과 예외 테스트")
    void maxLengthTest() {
        assertThatThrownBy(() -> ValidateUtils.validateCarNames(List.of("abcdefg")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("차 이름 중복 예외 테스트")
    void invalidNameTest() {
        assertThatThrownBy(() -> ValidateUtils.validateCarNames(List.of("pobi", "pobi")))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("시도횟수 0회 예외 테스트")
    void tryNumberZeroTest() {
        assertThatThrownBy(() -> ValidateUtils.validateTryNumber(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시도 횟수 음수 예외 테스트")
    void tryNumberNegativeTest() {
        assertThatThrownBy(() -> ValidateUtils.validateTryNumber(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
