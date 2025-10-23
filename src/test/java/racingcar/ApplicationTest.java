package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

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

    @Test
    void 예외_자동차_이름이_중복되는_경우() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,pobi,woni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("중복된 자동차 이름이 존재합니다.")
        );
    }

    @ValueSource(strings = {"pobi,,woni", "pobi,woni,", ",pobi,woni", "pobi, ,woni"})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_자동차_이름이_빈_값일_경우(final String input) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(input, "5"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("자동차 이름이 빈 값일 수 없습니다.")
        );
    }

    @Test
    void 예외_레이싱_라운드가_1보다_작을_경우() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("레이싱 라운드가 1보다 작을 수 없습니다.")
        );
    }

    @ValueSource(strings = {"ㄱㄴㄷ", "abc", "!@#"})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_레이싱_라운드가_숫자가_아닐_경우(final String input) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", input))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("숫자만 입력할 수 있습니다.")
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
