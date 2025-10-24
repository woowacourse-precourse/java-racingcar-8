package racingcar.racinggame.predicate;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ThresholdMovePredicateTest {

    @ParameterizedTest
    @CsvSource(value = {"5,true", "6,true", "4,false"})
    void 경계값_이상일_경우_true_반환(long value, boolean expected) {
        Long threshold = 5L;
        ThresholdMovePredicate thresholdMovePredicate = new ThresholdMovePredicate(value, threshold);

        assertThat(thresholdMovePredicate.canMove()).isEqualTo(expected);
    }
}
