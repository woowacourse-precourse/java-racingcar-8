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
    void shouldSuccess_whenValidInput() {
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
    void shouldSuccess_whenValidInputWithRaceCount() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "2");
                    assertThat(output())
                            .contains("pobi : --", "woni : ", "최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP, MOVING_FORWARD, STOP
        );
    }

    @DisplayName("자동차 이릅 입력 시 빈 값을 입력하면 예외 발생")
    @Test
    void shouldThrowException_whenCarNamesInputEmpty() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", "2"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("null이거나 비어")
        );
    }


    @DisplayName("시도 횟수 입력 시 빈 값을 입력하면 예외 발생")
    @Test
    void shouldThrowException_whenRaceCountInputEmpty() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi, woni,jun", "", " "))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("null이거나 비어")
        );
    }

    @DisplayName("입력 두가지 다 빈 값을 입력하면 예외 발생")
    @Test
    void shouldThrowException_whenBothInputEmpty() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", ""))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("null이거나 비어")
        );
    }

    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    @Test
    void shouldThrowException_whenNameTooLong() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobiii,woni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("이름")
        );
    }

    @DisplayName("자동차 이름이 중복이면 예외 발생")
    @Test
    void shouldThrowException_whenDuplicateNames() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,pobi,jun", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("이름")
        );
    }

    @DisplayName("자동차 이름이 비어 있거나 공백을 포함하면 예외 발생")
    @Test
    void shouldThrowException_whenNameEmptyOrBlank() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",woni,jun", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("1~5자")
        );
    }

    @DisplayName("시도 횟수 입력값을 정수로 바꿀 수 없는 경우 예외 발생")
    @Test
    void shouldThrowException_whenInvalidRaceCount() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,jun", "2.5"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("입력")
        );

        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,jun", "a"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("입력")
        );
    }

    @DisplayName("시도 횟수 입력값이 1 미만인 경우 예외 발생")
    @Test
    void shouldThrowException_whenRaceCountNegative() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-2"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("1 이상")
        );

        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("1 이상")
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
