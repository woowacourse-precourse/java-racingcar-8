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
    void 입력_프롬프트_테스트() {
        assertSimpleTest(() -> {
            run("pobi", "1"); // 테스트를 위해 임시 입력값 제공
            assertThat(output()).contains(
                    "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)",
                    "시도할 횟수는 몇 회인가요?"
            );
        });
    }

    @Test
    void 자동차_이름_공백_예외_테스트() {
        assertSimpleTest(() -> {
            // 이름이 쉼표(,) 사이에서 비어있는 경우 (e.g., ",,pobi")
            assertThatThrownBy(() -> runException(",,pobi", "1"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 이름이 아예 비어있는 경우
            assertThatThrownBy(() -> runException("", "1"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 시도_횟수_숫자_아님_예외_테스트() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("pobi,woni", "a"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 시도_횟수_1_미만_예외_테스트() {
        assertSimpleTest(() -> {
            // 시도 횟수가 비어있는 경우
            assertThatThrownBy(() -> runException("pobi,woni", ""))
                    .isInstanceOf(IllegalArgumentException.class);

            // 시도 횟수가 0인 경우
            assertThatThrownBy(() -> runException("pobi,woni", "0"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}