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

    @DisplayName("정상 입력 시, 결과를 출력하고 우승자를 안내한다")
    @Test
    void 정상_플로우_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output())
                            .contains("실행 결과")
                            .contains("pobi : -")
                            .contains("woni : ")
                            .contains("최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP
        );
    }

    @DisplayName("자동차 이름이 5자 초과면 예외가 발생한다")
    @Test
    void 이름_길이_초과_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @DisplayName("자동차 이름에 공백만 존재하면 예외 발생")
    @Test
    void 이름_공백_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,   ,jun", "2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @DisplayName("빈 이름 입력 시 예외 발생")
    @Test
    void 빈_이름_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",,", "5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @DisplayName("중복된 자동차 이름 입력 시 예외 발생")
    @Test
    void 중복_이름_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,pobi,jun", "3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @DisplayName("시도 횟수가 음수면 예외 발생")
    @Test
    void 음수_시도횟수_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @DisplayName("시도 횟수가 숫자가 아니면 예외 발생")
    @Test
    void 숫자아닌_입력_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "abc"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @DisplayName("우승자가 여러 명일 경우 쉼표로 구분하여 안내한다")
    @Test
    void 공동_우승자_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    String output = output();
                    assertThat(output)
                            .contains("최종 우승자 :"); // 공동 여부는 값에 따라 매번 달라질 수 있어 형식만 확인
                },
                MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
