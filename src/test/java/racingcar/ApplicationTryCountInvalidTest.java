package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTryCountInvalidTest extends NsTest {

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "a", "1.2", " ", ""})
    void invalid_try_count_throws(String bad) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", bad))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
