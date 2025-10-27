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
    void 공동_우승자() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("momo,harry", "1");
                    assertThat(output()).contains("momo : -", "harry : -", "최종 우승자 : momo, harry");
                },
                MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    void 이름_비어있을경우_예외발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("momo, ", "5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 이름_5자_초과일시_예외발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("momomo,harrypotter", "5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }


    @Test
    void 시도_횟수가_0일경우_예외발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("momo,harry", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도_횟수가_음수일경우_예외발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("momo,harry", "-1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도_횟수가_숫자가_아닐경우_예외발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("momo,harry", "m"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
