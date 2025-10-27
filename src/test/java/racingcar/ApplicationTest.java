package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ApplicationTest extends NsTest {

    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("자동차 3대를 경주 5회 진행")
    void 기능_테스트_전체_출력_일치() {
        // given
        assertRandomNumberInRangeTest(
                () -> {
                    // when
                    run("pobi,woni,jun", "5");

                    // then
                    assertThat(output()).contains(
                            "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)",
                            "시도할 횟수는 몇 회인가요?",

                            "실행 결과",
                            "pobi : -",
                            "woni : ",
                            "jun : -",

                            "pobi : --",
                            "woni : -",
                            "jun : --",

                            "pobi : ---",
                            "woni : --",
                            "jun : ---",

                            "pobi : ----",
                            "woni : ---",
                            "jun : ----",

                            "pobi : -----",
                            "woni : ----",
                            "jun : -----",

                            "최종 우승자 : pobi, jun"
                    );
                },
                MOVING_FORWARD, STOP, MOVING_FORWARD,
                MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD,
                MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD,
                MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD,
                MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    @DisplayName("잘못된 이름 포함 시 예외 발생")
    void 예외_테스트() {
        // given & when & then
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("이름은 5자 이하여야 합니다.")
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}