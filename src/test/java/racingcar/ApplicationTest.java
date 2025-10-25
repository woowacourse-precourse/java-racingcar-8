package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.exception.ExceptionMessage;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 기능_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // *** 예외 테스트 *** //

    @ParameterizedTest
    @ValueSource(strings = {" ", "\t", "\n"})
    void Should_ThrowException_When_InputCarNamesBlank(String carNames) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(carNames, "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(ExceptionMessage.INPUT_CAR_NAMES_BLANK)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"aaa,bbb,", "aaa,,ccc", ",bbb,ccc", "aaa, ,ccc"})
    void Should_ThrowException_When_CarNameBlank(String carNames) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(carNames, "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(ExceptionMessage.CAR_NAME_BLANK)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"abcabc", "a,abcabc,b"})
    void Should_ThrowException_When_CarNameTooLong(String carNames) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(carNames, "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(ExceptionMessage.CAR_NAME_TOO_LONG)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"aaa,aaa,bbb"})
    void Should_ThrowException_When_CarNameDuplicate(String carNames) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(carNames, "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(ExceptionMessage.CAR_NAME_DUPLICATE)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {" ", "\t", "\n"})
    void Should_ThrowException_When_InputAttemptsBlank(String attempts) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("aaa,bbb,ccc", attempts))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(ExceptionMessage.INPUT_ATTEMPTS_BLANK)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"111111111111111", "1.1", "a"})
    void Should_ThrowException_When_AttemptsNotInteger(String attempts) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("aaa,bbb,ccc", attempts))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(ExceptionMessage.ATTEMPTS_NOT_INTEGER)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1"})
    void Should_ThrowException_When_AttemptsNotPositive(String attempts) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("aaa,bbb,ccc", attempts))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(ExceptionMessage.ATTEMPTS_NOT_POSITIVE)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
