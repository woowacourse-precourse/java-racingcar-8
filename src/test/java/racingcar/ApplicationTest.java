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
    void 이름_입력이_비어있으면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 이름이_중복되면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,pobi", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 이름이_중복되면_예외2_대소문자() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,Pobi", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 자동차_이름이_하나만_들어온_경우() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자가_쉼표가_아니면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi:woni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 이름_입력이_쉼표로_시작하면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",pobi,woni,", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 이름_입력이_쉼표로_끝나면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    
    @Test
    void 시도_횟수가_양의_정수가_아니면_예외1_숫자아님() {

        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "abc"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 시도_횟수가_양의_정수가_아니면_예외2_0() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 시도_횟수가_양의_정수가_아니면_예외3_음수() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도_횟수_입력을_안_하면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "\n"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 전진_4부터9가_주어졌을_때_1칸씩_전진() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains(
                            "pobi : -",
                            "woni : -",
                            "최종 우승자 : pobi,woni"
                    );
                },
                MOVING_FORWARD, 9
        );
    }

    // [추가] 3.2.2, 3.2.4 (0~3일 때 멈춤, 후진X) 검증
    @Test
    void 정지_0부터3이_주어졌을_때_멈춤() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "3");
                    assertThat(output()).contains(
                            "pobi : ",
                            "woni : ",
                            "최종 우승자 : pobi,woni"
                    );
                },
                STOP, 0
        );
    }

    @Test
    void 단독_우승자_테스트_가장_많이_전진한_차() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "2");
                    assertThat(output()).contains("최종 우승자 : pobi");
                },
                // 1회차
                MOVING_FORWARD, STOP, MOVING_FORWARD,
                // 2회차
                9, 8, STOP
        );
    }

    @Test
    void 공동_우승자_테스트_전부_출력_쉼표_구분() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "2");
                    assertThat(output()).contains("최종 우승자 : pobi,jun");
                },
                // 1회차
                MOVING_FORWARD, STOP, 9,
                // 2회차
                9, 8, MOVING_FORWARD
        );
    }

    @Test
    void 아무도_우승자가_없는_경우_전원_공동_우승_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains("최종 우승자 : pobi,woni");
                },
                STOP, 0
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
