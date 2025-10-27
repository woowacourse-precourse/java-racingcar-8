package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.Application;

class RacingCarGameTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("여러 라운드 진행 후 우승자가 결정된다")
    void start_ReturnsWinner_AfterMultipleRounds() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "3");
                    assertThat(output()).contains(
                            // 1라운드
                            "pobi : -",
                            "woni : ",
                            // 2라운드
                            "pobi : --",
                            "woni : -",
                            // 3라운드
                            "pobi : ---",
                            "woni : -",
                            "최종 우승자 : pobi"
                    );
                },
                // 1라운드
                MOVING_FORWARD, STOP,
                // 2라운드
                MOVING_FORWARD, MOVING_FORWARD,
                // 3라운드
                MOVING_FORWARD, STOP
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
