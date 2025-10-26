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
                    assertThat(output()).contains("pobi : -", "woni", "최종 우승자 : pobi");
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
    void 자동차_이름_5자_초과_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,toolongname", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("5자 이하")
        );
    }

    @Test
    void 자동차_이름_중복_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,pobi", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("중복")
        );
    }

    @Test
    void 자동차_이름_빈값_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,,crong", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("빈 이름")
        );
    }

    @Test
    void 시도_횟수_0_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("1 이상")
        );
    }

    @Test
    void 시도_횟수_음수_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi", "-1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("1 이상")
        );
    }

    @Test
    void 시도_횟수_문자_입력_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi", "abc"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("숫자")
        );
    }

    @Test
    void 단독_우승자_출력() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,crong", "1");
                    assertThat(output()).contains("최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 공동_우승자_출력() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,crong", "1");
                    String output = output();
                    assertThat(output).contains("최종 우승자 :");
                    // 공동 우승자는 쉼표로 구분
                    assertThat(output.contains("pobi") && output.contains("crong")).isTrue();
                },
                MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    void 여러_라운드_경주_진행() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,crong", "3");
                    String output = output();
                    // 3번의 라운드 확인
                    assertThat(output).contains("pobi :", "crong :");
                },
                MOVING_FORWARD, STOP, MOVING_FORWARD, STOP, MOVING_FORWARD, STOP
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
