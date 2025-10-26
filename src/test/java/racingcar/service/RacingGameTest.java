package racingcar.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 자동차_전진_정지_경계값_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    RacingGame game = new RacingGame(List.of("지눅", "진욱"));
                    game.playOneRound();

                    assertThat(game.getWinnerResult()).containsExactly("지눅");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 라운드_결과_문자_포멧팅_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    RacingGame game = new RacingGame(List.of("지눅", "진욱"));
                    game.playOneRound();

                    String result = game.getRoundResult();
                    assertThat(result).contains("지눅 : -\n");
                    assertThat(result).contains("진욱 : \n");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 공동_우승자_테스트1() {
        assertRandomNumberInRangeTest(
                () -> {
                    RacingGame game = new RacingGame(List.of("지눅", "진욱", "지눌"));
                    game.playOneRound();

                    assertThat(game.getWinnerResult())
                            .containsExactlyInAnyOrder("지눅", "진욱", "지눌");
                },
                MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    void 공동_우승자_테스트2() {
        assertRandomNumberInRangeTest(
                () -> {
                    RacingGame game = new RacingGame(List.of("지눅", "진욱", "지눌"));
                    game.playOneRound();

                    assertThat(game.getWinnerResult())
                            .containsExactlyInAnyOrder("지눅", "진욱");
                },
                MOVING_FORWARD, MOVING_FORWARD, STOP
        );
    }

    @Test
    void 단일_차량_우승_테스트1() {
        assertRandomNumberInRangeTest(
                () -> {
                    RacingGame game = new RacingGame(List.of("지눅"));
                    game.playOneRound();

                    assertThat(game.getWinnerResult()).containsExactly("지눅");
                },
                MOVING_FORWARD
        );
    }

    @Test
    void 단일_차량_우승_테스트2() {
        assertRandomNumberInRangeTest(
                () -> {
                    RacingGame game = new RacingGame(List.of("지눅"));
                    game.playOneRound();

                    assertThat(game.getWinnerResult()).containsExactly("지눅");
                },
                STOP
        );
    }
}
