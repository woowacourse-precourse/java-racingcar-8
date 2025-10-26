package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
    @DisplayName("우승자가 여러명인 경우")
    void MultiWinnerTest() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,joe", "2");
                    assertThat(output()).contains("pobi : --", "woni : --", "joe : -", "최종 우승자 : pobi,woni");
                },
                MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD, //pobi: 1, woni: 1, joe: 1
                MOVING_FORWARD, MOVING_FORWARD, STOP //pobi: 2, woni: 2, joe: 1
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
    @DisplayName("라운드에 숫자가 아닌 입력이 오는 경우 예외 처리")
    void NumberExceptionTest() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,java,john", "five"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
