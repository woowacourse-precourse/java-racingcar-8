package racingcar.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingCarNameValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {"12345", "qwert", "ㅂㅈㄷㄱㅅ"})
    void 정상_이름_체크(String name) {
        // given
        List<String> names = List.of(name);

        // when  // then
        RacingCarNameValidator.validate(names);
    }

    @ParameterizedTest
    @NullSource
    void 이름_널_체크(String name) {
        // given
        List<String> names = Arrays.asList(name);

        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> RacingCarNameValidator.validate(names))
                .withMessage("이름이 비어있습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  ", "\t", "\n"})
    void 이름_공백_체크(String name) {
        // given
        List<String> names = List.of(name);

        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> RacingCarNameValidator.validate(names))
                .withMessage("이름이 비어있습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"123456", "qwerty", "ㅂㅈㄷㄱㅅㅁ"})
    void 이름_5자_초과_체크(String name) {
        // given
        List<String> names = List.of(name);

        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> RacingCarNameValidator.validate(names))
                .withMessage("이름은 5자 이하만 가능합니다.");
    }

    @Test
    void 중복_이름_체크() {
        // given
        List<String> names = List.of("pobi", "woni", "pobi");

        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> RacingCarNameValidator.validate(names))
                .withMessage("중복된 이름이 존재합니다.");
    }
}
