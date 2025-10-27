package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    /*@AfterEach
    void 콘솔_닫기() {
        Console.close();
    }*/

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
    void 자동차이름_공백_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi, ", "1"))
                    .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 자동차이름_중복_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi, woni, pobi", "2"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 자동차이름_5자_초과_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("poooobi, woni, pobi", "3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도횟수_0이하_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi, jun", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도횟수_숫자아님_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi, jun", "woni"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
