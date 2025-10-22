package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class GameRuleTest {
    private final GameRule gameRule = new GameRule();

    @ParameterizedTest
    @ValueSource(strings = {"pobi", "woni", "jun", "name"})
    void 유효한_자동차_이름(String name) {
        assertThatCode(() -> gameRule.validateCarName(name))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {"longName", " ", ""})
    void 유효하지_않은_자동차_이름(String name) {
        assertThatThrownBy(() -> gameRule.validateCarName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"5", "0", "100"})
    void 유효한_횟수_문자열_숫자_파싱(String roundsString) {
        assertThat(gameRule.parseAndValidateRounds(roundsString))
                .isEqualTo(Integer.parseInt(roundsString));
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "abc", "", " ", " 5 "})
    void 유효하지_않은_문자열_예외(String roundsString) {
        assertThatThrownBy(() -> gameRule.parseAndValidateRounds(roundsString))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
