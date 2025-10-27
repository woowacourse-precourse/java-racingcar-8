package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Nested
    @DisplayName("정상 동작")
    class HappyPath {
        @Test
        @DisplayName("[정상] 랜덤값에 따라 이동/정지 후 우승자 출력")
        void 랜덤_전진_테스트() {
            assertRandomNumberInRangeTest(
                    () -> {
                        run("pobi,woni", "1");
                        assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
                    },
                    MOVING_FORWARD, STOP
            );
        }

        @Test
        @DisplayName("[정상] 큰 라운드 수도 정상 처리")
        void 큰_라운드_정상() {
            assertSimpleTest(() -> {
                run("pobi,woni", "100");
                assertThat(output()).contains("최종 우승자");
            });
        }

        @Test
        @DisplayName("[정상] 단일 참가자는 항상 본인이 우승자")
        void 단일_참가자_정상() {
            assertSimpleTest(() -> {
                run("pobi", "2");
                assertThat(output()).contains("최종 우승자 : pobi");
            });
        }

        @Test
        @DisplayName("[정상] 공동 우승자는 쉼표로 모두 출력")
        void 공동_우승자() {
            assertRandomNumberInRangeTest(() -> {
                run("pobi,jun", "1");
                assertThat(output()).contains("최종 우승자 : pobi, jun");
            }, 4, 4);
        }
    }


    @Nested
    @DisplayName("이름 검증")
    class NameValidation {
        @ParameterizedTest
        @CsvSource({
                "'pobi,javaji',1",   // 길이 초과
                "'pobi,pobi',1",     // 중복
                "'pobi,,woni',1",    // 빈 토큰
                "'pobi, pobi',1",    // 공백만 다른 중복
                "'',1"               // 이름 전체 빈 값
        })
        @DisplayName("[예외] 잘못된 이름 입력 케이스")
        void 이름_예외(String names, String rounds) {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException(names, rounds))
                            .isInstanceOf(IllegalArgumentException.class));
        }

        @Test
        @DisplayName("[정상] 이름 토큰 트리밍 후 정상 동작")
        void 이름_트리밍_정상() {
            assertSimpleTest(() -> {
                run("  pobi  ,  woni  ", "1");
                assertThat(output()).contains("최종 우승자");
            });
        }
    }


    @Nested
    @DisplayName("라운드 입력 검증")
    class RoundValidation {
        @ParameterizedTest
        @NullSource
        @ValueSource(strings = { "-1", "0", "3.5", "   " })
        @DisplayName("[예외] 유효하지 않은 라운드 입력")
        void 라운드_예외(String rounds) {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException("pobi,woni", rounds))
                            .isInstanceOf(IllegalArgumentException.class));
        }

        @ParameterizedTest
        @ValueSource(strings = { " 3 ", "+3", "001" })
        @DisplayName("[정상] 허용된 라운드 입력값")
        void 허용된_입력(String rounds) {
            assertSimpleTest(() -> {
                run("pobi,woni", rounds);
                assertThat(output()).contains("최종 우승자");
            });
        }
    }

    @Nested
    @DisplayName("로직 단위 테스트")
    class RacingGameLogicTest {
        private int distanceOf(java.util.List<String> lines, String name) {
            for (String line : lines) {
                if (line.startsWith(name + " : ")) {
                    int idx = line.indexOf(" : ") + 3;
                    return line.length() - idx;
                }
            }
            throw new AssertionError("차량 라인 없음: " + name);
        }

        private racingcar.domain.Cars carsOf(String... names) {
            return racingcar.domain.Cars.fromNames(java.util.Arrays.asList(names));
        }

        private java.util.function.IntSupplier rngByRandoms() {
            return () -> camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9);
        }

        @Test
        @DisplayName("랜덤값 0~3이면 이동하지 않는다")
        void stop_when_random_is_0_to_3() {
            assertRandomNumberInRangeTest(() -> {
                var game0 = new racingcar.domain.RacingGame(rngByRandoms(), 4);
                var cars0 = game0.playRound(carsOf("pobi"));
                assertThat(distanceOf(cars0.renderLines(), "pobi")).isZero();

                var game3 = new racingcar.domain.RacingGame(rngByRandoms(), 4);
                var cars3 = game3.playRound(carsOf("pobi"));
                assertThat(distanceOf(cars3.renderLines(), "pobi")).isZero();
            }, 0, 3);
        }

        @Test
        @DisplayName("랜덤값 4~9이면 이동한다")
        void move_when_random_is_4_to_9() {
            assertRandomNumberInRangeTest(() -> {
                var game4 = new racingcar.domain.RacingGame(rngByRandoms(), 4);
                var cars4 = game4.playRound(carsOf("pobi"));
                assertThat(distanceOf(cars4.renderLines(), "pobi")).isEqualTo(1);

                var game9 = new racingcar.domain.RacingGame(rngByRandoms(), 4);
                var cars9 = game9.playRound(carsOf("pobi"));
                assertThat(distanceOf(cars9.renderLines(), "pobi")).isEqualTo(1);
            }, 4, 9);
        }

        @Test
        @DisplayName("여러 차량일 때 삽입 순서대로 랜덤값이 소비된다")
        void consumption_order_with_multiple_cars() {
            // 시퀀스: pobi=3(정지), woni=4(이동)
            assertRandomNumberInRangeTest(() -> {
                var game = new racingcar.domain.RacingGame(rngByRandoms(), 4);
                var after = game.playRound(carsOf("pobi", "woni"));
                var lines = after.renderLines();

                assertThat(distanceOf(lines, "pobi")).isEqualTo(0);
                assertThat(distanceOf(lines, "woni")).isEqualTo(1);
            }, 3, 4);
        }

        @Test
        @DisplayName("우승자 계산: 2라운드 시나리오 검증(공동우승)")
        void winner_names_after_two_rounds() {
            // 라운드1: pobi=4(이동), jun=3(정지)
            // 라운드2: pobi=0(정지), jun=9(이동) -> 공동우승
            assertRandomNumberInRangeTest(() -> {
                var game = new racingcar.domain.RacingGame(rngByRandoms(), 4);
                var state = carsOf("pobi", "jun");
                state = game.playRound(state);
                state = game.playRound(state);

                assertThat(state.winnersCsv()).isEqualTo("pobi, jun");

                var lines = state.renderLines();
                assertThat(distanceOf(lines, "pobi")).isEqualTo(1);
                assertThat(distanceOf(lines, "jun")).isEqualTo(1);
            }, 4, 3, 0, 9);
        }
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
