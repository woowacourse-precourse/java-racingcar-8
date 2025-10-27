package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Nested
    @DisplayName("기능 테스트")
    class 기능_테스트 {

        @Test
        @DisplayName("일부 차량만 이동한 경우 우승자가 단일로 표시되어야 한다")
        void should_DisplaySingleWinner_When_OnlyOneCarMoves() {
            assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "2");
                    assertThat(output())
                        .contains("pobi : --")
                        .contains("woni : ")
                        .contains("최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP, 
                MOVING_FORWARD, STOP
            );
        }

        @Test
        @DisplayName("모든 차량이 이동하지 않은 경우 공동 우승자가 표시되어야 한다")
        void should_DisplayMultipleWinners_When_AllCarsDoNotMove() {
            assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output())
                        .contains("pobi : ")
                        .contains("woni : ")
                        .contains("최종 우승자 : pobi, woni");
                },
                STOP, STOP
            );
        }

        @Test
        @DisplayName("모든 차량이 이동한 경우 공동 우승자가 표시되어야 한다")
        void should_DisplayMultipleWinners_When_AllCarsMove() {
            assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output())
                        .contains("pobi : -")
                        .contains("woni : -")
                        .contains("최종 우승자 : pobi, woni");
                },
                MOVING_FORWARD, MOVING_FORWARD
            );
        }
    }

    @Nested
    @DisplayName("예외 테스트")
    class 예외_테스트 {

        @Test
        @DisplayName("이름에 공백이 포함된 경우 예외가 발생해야 한다")
        void should_ThrowException_When_NameContainsWhitespace() {
            assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi, woni", "1"))
                    .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        @DisplayName("자동차 이름이 5자를 초과한 경우 예외가 발생해야 한다")
        void should_ThrowException_When_NameLengthExceedsLimit() {
            assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woniii", "1"))
                    .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        @DisplayName("시도 횟수가 음수인 경우 예외가 발생해야 한다")
        void should_ThrowException_When_AttemptCountIsNegative() {
            assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-2"))
                    .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        @DisplayName("자동차 이름 입력이 비어있는 경우 예외가 발생해야 한다")
        void should_ThrowException_When_CarNamesAreEmpty() {
            assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", "1"))
                    .isInstanceOf(IllegalArgumentException.class)
            );
        }
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
