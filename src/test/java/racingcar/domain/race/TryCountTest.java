package racingcar.domain.race;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.interfaces.adapter.outbound.ErrorMessages;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TryCountTest {

    @ParameterizedTest
    @DisplayName("1이상의_자연수가_아닌_값이_들어올_경우")
    @ValueSource(strings = {"-1", "adfas212", "", "  ",})
    void 자연수가_아닌_값이_들어올_경우(String n) {
        assertThatThrownBy(() -> TryCount.of(n))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.TRY_COUNT_INTEGER_ERROR.formatObject());
    }
}