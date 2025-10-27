package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarsTest extends NsTest {

    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("공동 우승자를 정확히 찾는다")
    void findWinners_공동_우승() {
        Cars cars = new Cars(new String[]{"pobi", "woni", "jun"});

        assertRandomNumberInRangeTest(
                () -> cars.playRound(),
                MOVING_FORWARD, STOP, MOVING_FORWARD
        );

        List<String> winners = cars.findWinners();

        assertThat(winners).containsExactly("pobi", "jun");
    }

    @Test
    @DisplayName("여러 라운드 후 단독 우승자를 찾는다")
    void findWinners_단독_우승() {
        Cars cars = new Cars(new String[]{"pobi", "woni"});

        assertRandomNumberInRangeTest(
                () -> {
                    cars.playRound();
                    cars.playRound();
                },
                MOVING_FORWARD, STOP,
                MOVING_FORWARD, STOP
        );

        List<String> winners = cars.findWinners();

        assertThat(winners).containsExactly("pobi");
    }

    @Override
    protected void runMain() {
    }
}