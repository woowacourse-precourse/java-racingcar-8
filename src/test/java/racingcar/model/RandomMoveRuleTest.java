package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.generator.FixedNumberGenerator;
import racingcar.model.rule.MoveRule;
import racingcar.model.rule.RandomMoveRule;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class RandomMoveRuleTest {

    @Test
    @DisplayName("랜덤 값이 4 이상이면 이동 가능")
    void canMoveWhenValueIsFourOrMore() {
        MoveRule moveRule = new RandomMoveRule(new FixedNumberGenerator(4));
        assertThat(moveRule.canMove()).isTrue();

        moveRule = new RandomMoveRule(new FixedNumberGenerator(5));
        assertThat(moveRule.canMove()).isTrue();
    }

    @Test
    @DisplayName("랜덤 값이 4 미만이면 이동 불가")
    void canMoveWhenValueIsLessThanFour() {
        MoveRule moveRule = new RandomMoveRule(new FixedNumberGenerator(3));
        assertThat(moveRule.canMove()).isFalse();

        moveRule = new RandomMoveRule(new FixedNumberGenerator(0));
        assertThat(moveRule.canMove()).isFalse();
    }
}
