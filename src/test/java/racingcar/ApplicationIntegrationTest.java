package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationIntegrationTest extends NsTest {

    @Test
    void 공동_우승자_출력_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "3");
                    assertThat(output()).contains("최종 우승자 :");
                },
                5, 5, 5, 5, 5, 5, 5, 5, 5
        );
    }

    @Test
    void 자동차_이름_공백_제거_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi , woni , jun", "1");
                    assertThat(output()).contains("pobi", "woni", "jun");
                },
                4, 3, 4
        );
    }

    @Test
    void 빈_자동차_이름_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,,jun", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 중복_자동차_이름_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,pobi", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도_횟수_0_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도_횟수_음수_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도_횟수_문자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "abc"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 여러_라운드_실행_결과_확인() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "5");
                    String output = output();
                    assertThat(output).contains("pobi :");
                    assertThat(output).contains("woni :");
                    assertThat(output).contains("최종 우승자 :");
                },
                4, 4, 4, 4, 4, 3, 3, 3, 3, 3
        );
    }

    @Override
    protected void runMain() {
        Application.main(new String[]{});
    }
}