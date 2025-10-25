package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CustomApplicationTest extends NsTest {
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

    @DisplayName("예외 케이스 테스트 -  잘못된 자동차 이름")
    @ParameterizedTest
    @ValueSource(strings = {
            "",                     // 이름 입력 X
            "", "pobi,,jun",        // 이름 입력 X
            "pobipobi, woni",       // 이름 5자 초과
            "pobi,woni,pobi",       // 중복 이름
    })
    void invalidNameTest(String names) {
        // given
        // when
        // then
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(names, "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @DisplayName("예외 케이스 테스트 -  잘못된 시도 횟수")
    @ParameterizedTest
    @ValueSource(strings = {"0", "-1"})
    void invalidRoundNumberTest(String round) {
        // given
        // when
        // then
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,jun", round))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
