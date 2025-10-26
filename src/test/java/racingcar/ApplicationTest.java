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
    void 정상입력_동작() {
        assertSimpleTest(() -> {
            run("pobi,woni", "3");
            assertThat(output()).contains("최종 우승자");
        });
    }
    @Test
    void 단일_자동차_정상() {
        assertSimpleTest(() -> {
            run("pobi", "2");
            assertThat(output()).contains("최종 우승자 : pobi");
        });
    }

    @Test
    void 이름_길이_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 이름_중복_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,pobi", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 이름_빈토큰_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,,woni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 라운드_5초과_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "6"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 라운드_1미만_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 라운드_소수점_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "3.5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // 이름 입력은 trim() 후 중복을 검사하므로 "pobi, pobi"처럼 공백만 다른 경우도 중복으로 처리된다.
    @Test
    void 이름_공백만_다른_중복_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi, pobi", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // 라운드 입력값은 trim() 후 Integer.parseInt()로 처리되므로
    // 공백, '+' 기호, 선행 0 이 포함된 숫자도 정상적으로 허용된다.
    @Test
    void 라운드_공백포함_정상() {
        assertSimpleTest(() -> {
            run("pobi,woni", " 3 ");
            assertThat(output()).contains("최종 우승자");
        });
    }
    @Test
    void 라운드_플러스기호_허용_정책() {
        assertSimpleTest(() -> {
            run("pobi,woni", "+3");
            assertThat(output()).contains("최종 우승자");
        });
    }
    @Test
    void 라운드_선행0_허용_정책() {
        assertSimpleTest(() -> {
            run("pobi,woni", "001");
            assertThat(output()).contains("최종 우승자");
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
