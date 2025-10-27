package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingGame;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Nested
    @DisplayName("통합 테스트 (사용자 입출력)")
    class IntegrationTests {

        @Test
        @DisplayName("단독 우승자가 있는 경주를 성공적으로 진행한다.")
        void singleWinner() {
            assertRandomNumberInRangeTest(
                    () -> {
                        run("pobi,woni", "1");
                        assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
                    },
                    MOVING_FORWARD, STOP
            );
        }

        @Test
        @DisplayName("공동 우승자가 있는 경주를 성공적으로 진행한다.")
        void multipleWinners() {
            assertRandomNumberInRangeTest(
                    () -> {
                        run("pobi,woni,jun", "1");
                        assertThat(output()).contains(
                                "pobi : -",
                                "woni : -",
                                "jun : ",
                                "최종 우승자 : pobi, woni"
                        );
                    },
                    MOVING_FORWARD, MOVING_FORWARD, STOP
            );
        }

        @Test
        @DisplayName("여러 라운드의 경주를 성공적으로 진행한다.")
        void multipleRounds() {
            assertRandomNumberInRangeTest(
                    () -> {
                        run("pobi,woni", "2");
                        assertThat(output()).contains(
                                "pobi : -",
                                "woni : ",
                                "pobi : --",
                                "woni : -"
                        );
                    },
                    MOVING_FORWARD, STOP, MOVING_FORWARD, MOVING_FORWARD
            );
        }

        @Test
        @DisplayName("모든 자동차가 움직이지 않은 경우 모두가 우승자가 된다.")
        void allCarsNotMoving() {
            assertRandomNumberInRangeTest(
                    () -> {
                        run("pobi,woni,jun", "1");
                        assertThat(output()).contains(
                                "pobi : ",
                                "woni : ",
                                "jun : ",
                                "최종 우승자 : pobi, woni, jun"
                        );
                    },
                    STOP, STOP, STOP
            );
        }

        @Test
        @DisplayName("자동차 한 대로 경주를 진행한다.")
        void singleCar() {
            assertRandomNumberInRangeTest(
                    () -> {
                        run("pobi", "1");
                        assertThat(output()).contains("pobi : -", "최종 우승자 : pobi");
                    },
                    MOVING_FORWARD
            );
        }
    }

    @Nested
    @DisplayName("단위 테스트 (RacingCar)")
    class RacingCarUnitTests {

        @Test
        @DisplayName("자동차가 정상적으로 생성된다.")
        void createCar() {
            RacingCar car = new RacingCar("pobi");
            assertThat(car.getCarName()).isEqualTo("pobi");
            assertThat(car.getForwardCount()).isZero();
        }

        @ParameterizedTest
        @ValueSource(strings = {"a", "ab", "abc", "abcd", "abcde"})
        @DisplayName("자동차 이름이 1~5자인 경우 정상적으로 생성된다.")
        void validCarNameLength(String name) {
            RacingCar car = new RacingCar(name);
            assertThat(car.getCarName()).isEqualTo(name);
        }

        @Test
        @DisplayName("빈 문자열로 자동차를 생성하면 예외가 발생한다.")
        void emptyCarName() {
            assertThatThrownBy(() -> new RacingCar(""))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("빈 문자열");
        }

        @Test
        @DisplayName("null로 자동차를 생성하면 예외가 발생한다.")
        void nullCarName() {
            assertThatThrownBy(() -> new RacingCar(null))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest
        @ValueSource(strings = {"abcdef", "toolong", "verylongname"})
        @DisplayName("6자 이상의 이름으로 자동차를 생성하면 예외가 발생한다.")
        void tooLongCarName(String name) {
            assertThatThrownBy(() -> new RacingCar(name))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("5자");
        }
    }

    @Nested
    @DisplayName("단위 테스트 (RacingGame)")
    class RacingGameUnitTests {

        @Test
        @DisplayName("자동차 이름들로 게임이 정상적으로 생성된다.")
        void createGame() {
            RacingGame game = new RacingGame("pobi,woni,jun");
            assertThat(game.start()).hasSize(3);
        }

        @Test
        @DisplayName("쉼표로 구분된 자동차 이름들이 올바르게 파싱된다.")
        void parseCarNames() {
            RacingGame game = new RacingGame("pobi,woni");
            assertThat(game.start())
                    .extracting(RacingCar::getCarName)
                    .containsExactly("pobi", "woni");
        }

        @Test
        @DisplayName("잘못된 자동차 이름이 포함되어 있으면 예외가 발생한다.")
        void invalidCarNameInGame() {
            assertThatThrownBy(() -> new RacingGame("pobi,toolongname"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("빈 이름이 포함되어 있으면 예외가 발생한다.")
        void emptyCarNameInGame() {
            assertThatThrownBy(() -> new RacingGame("pobi,,woni"))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("예외 테스트 (입출력)")
    class ExceptionTests {

        @Test
        @DisplayName("자동차 이름이 5자를 초과하면 예외가 발생한다.")
        void carNameTooLong() {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        @DisplayName("빈 자동차 이름이 입력되면 예외가 발생한다.")
        void emptyCarNameInput() {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException("pobi,,woni", "1"))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        @DisplayName("시도 횟수가 숫자가 아니면 예외가 발생한다.")
        void attemptCountNotNumber() {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException("pobi,woni", "abc"))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        @DisplayName("시도 횟수가 음수이면 예외가 발생한다.")
        void negativeAttemptCount() {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException("pobi,woni", "-1"))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        @DisplayName("모든 자동차 이름이 빈 문자열이면 예외가 발생한다.")
        void allEmptyCarNames() {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException(",,", "1"))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }
    }

    @Nested
    @DisplayName("경계값 테스트")
    class BoundaryTests {

        @Test
        @DisplayName("시도 횟수가 0인 경우 정상적으로 처리된다.")
        void zeroAttemptCount() {
            assertSimpleTest(() -> {
                run("pobi,woni", "0");
                assertThat(output()).contains("최종 우승자 : pobi, woni");
            });
        }

        @Test
        @DisplayName("자동차 이름이 정확히 5자인 경우 정상적으로 처리된다.")
        void exactlyFiveCharacterName() {
            assertRandomNumberInRangeTest(
                    () -> {
                        run("abcde", "1");
                        assertThat(output()).contains("abcde : -");
                    },
                    MOVING_FORWARD
            );
        }

        @Test
        @DisplayName("많은 수의 자동차로 경주를 진행한다.")
        void manyCars() {
            assertRandomNumberInRangeTest(
                    () -> {
                        run("a,b,c,d,e,f,g,h", "1");
                        assertThat(output()).contains("a :", "b :", "c :", "d :", "e :", "f :", "g :", "h :");
                    },
                    MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD,
                    MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD
            );
        }
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}