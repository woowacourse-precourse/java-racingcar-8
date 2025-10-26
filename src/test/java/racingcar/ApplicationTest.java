package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import camp.nextstep.edu.missionutils.test.NsTest;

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
                MOVING_FORWARD, STOP);
    }

    @Test
    void 이름_빈문자열() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("", "1"))
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 이름_공백만() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("   ", "1"))
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 이름_끝쉼표() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("pobi,ji,", "1"))
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 이름_연속쉼표() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("pobi,,ji", "1"))
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 이름_다섯자초과() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("pobi,javaji", "1")) // "javaji" = 6자
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 이름_중복() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("pobi,pobi", "1"))
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 이름_공백토큰포함() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("pobi,   ", "1"))
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 시도횟수_공백문자열() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("pobi,ji", "   "))
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 시도횟수_숫자아님() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("pobi,ji", "abc"))
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 시도횟수_제로() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("pobi,ji", "0"))
                .isInstanceOf(IllegalArgumentException.class));
    }

    @Override
    public void runMain() {
        Application.main(new String[] {});
    }
}
