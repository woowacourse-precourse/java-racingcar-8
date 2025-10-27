package racingcar.model;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import racingcar.model.strategy.RandomMovingRule;

class RandomMovingRuleTest {
    @Test
    void 규칙_생성() {
        // given
        RandomMovingRule randomMovingRule = RandomMovingRule.create();

        // expect
        assertThat(randomMovingRule).isNotNull();
    }

    @Test
    void 무작위_값이_4이상_반환_시_전진_가능() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    RandomMovingRule rule = RandomMovingRule.create();

                    // expected
                    assertThat(rule.movable()).isTrue();
                },
                4, 5, 6, 7, 8, 9
        );
    }

    @Test
    void 무작위_값이_3이하_반환_시_전진_불가능() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    RandomMovingRule rule = RandomMovingRule.create();

                    // expected
                    assertThat(rule.movable()).isFalse();
                },
                0, 1, 2, 3
        );
    }

    @Test
    void 무작위_값이_경계값인_4_반환_시_전진_가능() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    RandomMovingRule rule = RandomMovingRule.create();

                    // expected
                    assertThat(rule.movable()).isTrue();
                },
                4
        );
    }

}
