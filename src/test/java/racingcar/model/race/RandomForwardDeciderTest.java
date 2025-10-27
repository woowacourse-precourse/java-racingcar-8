package racingcar.model.race;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RandomForwardDeciderTest {
    private static final int LOWER_BOUND = 0;
    private static final int UPPER_BOUND = 9;
    private static final int LEAST_TO_FORWARD = 4;

    private final RandomForwardDecider forwardDecider = new RandomForwardDecider(
            LOWER_BOUND,
            UPPER_BOUND,
            LEAST_TO_FORWARD
    );

    @Test
    void 무작위_값이_경계_값_미만이라면_false를_반환한다() {
        assertRandomNumberInRangeTest(
                () -> assertThat(forwardDecider.shouldForward()).isFalse(),
                LEAST_TO_FORWARD - 1
        );
    }

    @Test
    void 무작위_값이_경계_값_이상이라면_true를_반환한다() {
        assertRandomNumberInRangeTest(
                () -> assertThat(forwardDecider.shouldForward()).isTrue(),
                LEAST_TO_FORWARD
        );
    }
}
