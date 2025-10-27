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
    @DisplayName("공동 우승자가 여러 명일 때 쉼표로 구분하여 출력")
    void 공동_우승자_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni,jun", "1");
                assertThat(output()).contains("최종 우승자 : pobi, woni, jun");
            },
            MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    @DisplayName("자동차 이름이 빈 문자열이면 예외 발생")
    void 빈_자동차_이름_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,,woni", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("자동차 이름이 공백만 있으면 예외 발생")
    void 공백_자동차_이름_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("   ", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("시도 횟수가 0이면 예외 발생")
    void 시도_횟수_0_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,woni", "0"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("시도 횟수가 음수이면 예외 발생")
    void 시도_횟수_음수_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,woni", "-1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 아니면 예외 발생")
    void 시도_횟수_문자_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,woni", "abc"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("자동차 이름이 정확히 5자일 때 정상 동작")
    void 자동차_이름_5자_정상_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("abcde,woni", "1");
                assertThat(output()).contains("abcde", "woni");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    @DisplayName("자동차 이름이 정확히 1자일 때 정상 동작")
    void 자동차_이름_1자_정상_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("a,b", "1");
                assertThat(output()).contains("a", "b");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    @DisplayName("자동차가 1대만 있을 때 정상 동작")
    void 자동차_1대_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi", "1");
                assertThat(output()).contains("pobi", "최종 우승자 : pobi");
            },
            MOVING_FORWARD
        );
    }

    @Test
    @DisplayName("여러 회차 진행 시 각 회차마다 결과 출력")
    void 여러_회차_진행_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "3");
                String output = output();
                assertThat(output).contains("pobi", "woni", "최종 우승자");
            },
            MOVING_FORWARD, STOP, MOVING_FORWARD, MOVING_FORWARD, STOP, STOP
        );
    }

    @Test
    @DisplayName("자동차 이름에 특수문자가 포함되면 예외 발생")
    void 특수문자_포함_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("po!bi,w-oni", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("한글 자동차 이름은 정상 동작")
    void 한글_이름_정상_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("포비,우니", "1");
                assertThat(output()).contains("포비", "우니");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    @DisplayName("숫자가 포함된 자동차 이름은 정상 동작")
    void 숫자_포함_이름_정상_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("car1,car2", "1");
                assertThat(output()).contains("car1", "car2");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
