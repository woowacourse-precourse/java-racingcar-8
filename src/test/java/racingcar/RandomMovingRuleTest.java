package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RandomMovingRuleTest {
    @Test
    void 규칙_생성() {
        // given
        RandomMovingRule randomMovingRule = RandomMovingRule.create();

        // expect
        assertThat(randomMovingRule).isNotNull();
    }
}
