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
    void When_EmptyString_Expect_IllegalArgumentException() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void When_EmptyStringWithComma_Expect_IllegalArgumentException() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void When_NumericInput_Expect_WellDone() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("1234,56789,00000", "3");
                    assertThat(output()).contains("1234 : ---", "56789 : --", "00000 : -" ,"최종 우승자 : 1234");
                },
                MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD,
                MOVING_FORWARD, MOVING_FORWARD, STOP,
                MOVING_FORWARD, STOP, STOP
        );
    }

    @Test
    void When_EmptyDelimiterForParsing_Expect_IllegalArgumentException() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("jun[kim.skw" ,"10"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void When_inputContainingSpecialCharacters_Expect_WellDone() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("jun]],kim", "1");
                    assertThat(output()).contains("jun]] : -", "kim : ", "최종 우승자 : jun]]");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
