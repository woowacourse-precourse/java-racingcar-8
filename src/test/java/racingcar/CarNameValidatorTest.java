package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class CarNameValidatorTest {
    private void assertIllegalArgument(String name, String expectedMessage) {
        assertThatThrownBy(() -> CarNameValidator.validate(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(expectedMessage);
    }

    @Test
    void 이름_내_영문자가_아닌_문자가_있으면_예외() {
        assertIllegalArgument("pobi2", "이름 내 A-Za-z가 아닌 문자가 있습니다.");
    }

    @Test
    void 이름이_5자_초과면_예외(){
        assertIllegalArgument("iampobi", "이름이 5자 초과입니다.");
    }

    @Test
    void 이름_내_공백이_있으면_예외(){
        assertIllegalArgument("po bi", "이름 내 공백이 있습니다.");
    }
}
