package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 예외_테스트_자동차_이름_empty() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 예외_테스트_자동차_이름_5자_초과() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("sherlock,watson", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 예외_테스트_자동차_이름_비어있음() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("sher,,son", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 예외_테스트_자동차_이름_중복() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("sher,sher,wat", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 예외_테스트_시행횟수_empty() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("a,b", "\n" /* NsTest의 command 메서드에서 오류 발생. 60라인에 +\n이 필요하지 않나 싶음.*/))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 예외_테스트_시행횟수_숫자아님() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("a,b", "횟수"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 예외_테스트_시행횟수_0() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("a,b", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 예외_테스트_시행횟수_음수() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("a,b", "-5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 예외_테스트_시행횟수_큰수() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("a,b", "9999999999999999999999999995"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 대시_갯수() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi", "5");
                assertThat(output()).contains("pobi : ---");
            },
            MOVING_FORWARD, MOVING_FORWARD,STOP,STOP,MOVING_FORWARD
        );
    }

    @Test
    void 중복_우승자() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "1");
                assertThat(output()).contains("pobi : -", "woni : -", "최종 우승자 : pobi, woni");
            },
            MOVING_FORWARD, MOVING_FORWARD
        );
    }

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

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
