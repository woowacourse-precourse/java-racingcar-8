package racingcar.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest extends NsTest {

    @Test
    @DisplayName("단독 우승 케이스: pobi")
    void findWinners_single() {
        RacingGame game = new RacingGame("pobi, woni");

        assertRandomNumberInRangeTest(
                game::singleRound,
                4,3
        );

        List<String> winners = game.findWinners();
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("공동 우승 케이스: pobi, woni, jun")
    void findWinners_multiple() {
        RacingGame game = new RacingGame("pobi, woni, jun");

        // 라운드 1: pobi 1, woni 0, jun 1
        assertRandomNumberInRangeTest(
                game::singleRound,
                4,3, 5
        );

        // 라운드 2: pobi 1, woni 1, jun 1
        assertRandomNumberInRangeTest(
                game::singleRound,
                3, 9, 2
        );

        List<String> winners = game.findWinners();
        // 셋 모두 포함
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    // Application.main 호출 불필요
    @Override
    protected void runMain() {}
}
