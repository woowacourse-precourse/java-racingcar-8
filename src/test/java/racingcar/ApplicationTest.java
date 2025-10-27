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
    @DisplayName("[Given] 라운드3, 자동차 3대, 난수 {4,4,3} * 3  [When] 게임 실행  [Then] pobi 우승 출력")
    void givenThreeCarsAndThreeRounds_whenStartGame_thenPrintOneWinner() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "3");
                    assertThat(output())
                            .contains("pobi : ---", "woni : ", "jun : ", "최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP, STOP,
                MOVING_FORWARD, STOP, STOP,
                MOVING_FORWARD, STOP, STOP
        );
    }

    @Test
    @DisplayName("[Given] 라운드1, 자동차 3대, 난수 {4,4,3}  [When] 게임 실행  [Then] pobi,woni 공동 우승 출력")
    void givenThreeCarsAndOneRound_whenStartGame_thenPrintTwoWinnersOnTie() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "1");
                    assertThat(output())
                            .contains("pobi : -", "woni : -", "jun : ", "최종 우승자 : pobi, woni");
                },
                MOVING_FORWARD, MOVING_FORWARD, STOP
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
    @DisplayName("예외: 자동차 이름 비어있음")
    void 예외_빈_리스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(", , ", "3"))
                        .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    @DisplayName("예외: 중복 이름")
    void 예외_중복이름() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi, pobi, mark", "3"))
                        .isInstanceOf(IllegalArgumentException.class));
    }


    @Test
    @DisplayName("예외: 이름 길이 초과")
    void 예외_이름길이_초과() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외: 자동차 수 제한")
    void 예외_자동차수_초과() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji,mark,one,two,three,four"
                        + "five,six,seven,eight,nine,ten", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외: 시도횟수 공백 또는 빈 입력")
    void 예외_시도횟수_공백() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", " "))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외: 시도횟수 숫자 아님")
    void 예외_시도횟수_숫자아님() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji", "one"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외: 시도횟수 범위 초과")
    void 예외_시도횟수_범위초과() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji", "-4"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
