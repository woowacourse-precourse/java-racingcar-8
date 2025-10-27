package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.interfaces.adapter.outbound.ErrorMessages;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NameTest {

    @ParameterizedTest
    @DisplayName("이름에_공백이_들어갈_경우")
    @ValueSource(strings = {""," ", "  ", "  "})
    void 이름에_공백이_들어갈_경우(String n) {
        assertThatThrownBy(() -> new Name(n))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.CAR_NAME_EMPTY_ERROR.formatObject());
    }


    @ParameterizedTest
    @DisplayName("이름_길이가_6이상_일_경우")
    @ValueSource(strings = {"123456", "helloWorld", "println"})
    void 이름_길이가_6이상_일_경우(String n) {
        assertThatThrownBy(() -> new Name(n))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.CAR_NAME_LENGTH_ERROR.formatObject(n));
    }
}