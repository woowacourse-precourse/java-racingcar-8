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

    @DisplayName("정상 입력 시 자동차가 전진한다")
    @Test
    void shouldMoveCars_whenValidInput() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output())
                            .contains("pobi : -", "woni : ", "최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP
        );
    }

    @DisplayName("정상 입력으로 여러 라운드를 수행한다")
    @Test
    void shouldMoveCarsCorrectly_whenMultipleRounds() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "3");
                    assertThat(output())
                            .contains("pobi : --", "woni : -", "최종 우승자 : pobi");
                },
                MOVING_FORWARD, MOVING_FORWARD,
                MOVING_FORWARD, STOP,
                MOVING_FORWARD, STOP
        );
    }

    @DisplayName("모든 자동차가 동일 거리만큼 이동하면 공동 우승자를 출력한다")
    @Test
    void shouldPrintMultipleWinners_whenCarsHaveSameDistance() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "2");
                    assertThat(output())
                            .contains("pobi : --", "woni : --", "jun : --", "최종 우승자 : pobi, woni, jun");
                },
                MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD,
                MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @DisplayName("시도 횟수 입력이 비어있으면 예외 발생")
    @Test
    void shouldThrowException_whenRaceCountInputEmpty() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,jun", "", " "))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("입력값이 null이거나 비어있습니다.")
        );
    }

    @DisplayName("자동차 이름과 시도 횟수 입력 둘 다 비어있으면 예외 발생")
    @Test
    void shouldThrowException_whenBothInputsEmpty() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", ""))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("입력값이 null이거나 비어있습니다.")
        );
    }

    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    @Test
    void shouldThrowException_whenCarNameTooLong() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobiii,woni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("이름은 공백이 아닌 1~5자여야 합니다.")
        );
    }

    @DisplayName("자동차 이름이 중복이면 예외 발생")
    @Test
    void shouldThrowException_whenDuplicateCarNames() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,pobi,jun", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("자동차 이름은 중복될 수 없습니다.")
        );
    }

    @DisplayName("자동차 이름이 비어 있거나 공백이면 예외 발생")
    @Test
    void shouldThrowException_whenCarNameEmptyOrBlank() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",woni,jun", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("이름은 공백이 아닌 1~5자여야 합니다.")
        );
    }

    @DisplayName("시도 횟수 입력값이 숫자가 아니면 예외 발생")
    @Test
    void shouldThrowException_whenRaceCountInvalid() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,jun", "2.5"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("입력값은 정수여야 합니다.")
        );

        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,jun", "a"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("입력값은 정수여야 합니다.")
        );
    }

    @DisplayName("시도 횟수 입력값이 1 미만이면 예외 발생")
    @Test
    void shouldThrowException_whenRaceCountLessThanOne() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-2"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("시도 횟수는 1 이상이어야 합니다.")
        );

        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("시도 횟수는 1 이상이어야 합니다.")
        );
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
