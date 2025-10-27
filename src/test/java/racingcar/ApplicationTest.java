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
    @DisplayName("기능 테스트: 단독 우승")
    void 단독_우승_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains(
                            "pobi : -",
                            "woni : ",
                            "최종 우승자 : pobi"
                    );
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    @DisplayName("기능 테스트: 공동 우승")
    void 공동_우승_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains(
                            "pobi : -",
                            "woni : -",
                            "최종 우승자 : pobi, woni"
                    );
                },
                MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    @DisplayName("기능 테스트: 여러 라운드 누적")
    void 여러_라운드_누적_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi", "2");
                    assertThat(output()).contains(
                            "pobi : -",
                            "pobi : --",
                            "최종 우승자 : pobi"
                    );
                },
                MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    @DisplayName("예외 테스트: 이름 길이 5자 초과")
    void 이름_길이_초과_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woniwoni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("5자 이하")
        );
    }

    @Test
    @DisplayName("예외 테스트: 이름이 공백일 경우")
    void 이름_공백_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,,jun", "1")) // 이름이 비어있음
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("공백일 수 없습니다")
        );
    }

    @Test
    @DisplayName("예외 테스트: 시도 횟수가 숫자가 아님")
    void 시도_횟수_숫자_아님_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "a")) // "a"는 숫자가 아님
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("숫자여야 합니다")
        );
    }

    @Test
    @DisplayName("예외 테스트: 시도 횟수가 1 미만")
    void 시도_횟수_1미만_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0")) // "0"은 1 미만
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("1 이상이어야 합니다")
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}