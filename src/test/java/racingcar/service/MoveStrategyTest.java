package racingcar.service;

import static org.assertj.core.api.Assertions.*;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MoveStrategyTest {

    @Test
    @DisplayName("랜덤 값이 4 이상이면 이동할 수 있다.")
    void trueWhenRandomNumberIsFourOrMore() throws Exception{
        // given
        NumberGenerator numberGenerator = new FixNumberGenerator(4);
        MoveStrategy moveStrategy = new RandomMoveStrategy(numberGenerator);

        // when
        boolean result = moveStrategy.canMove();

        // then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("랜덤 값이 3 이하면 이동할 수 없다.")
    void falseWhenRandomNumberIsThreeOrLess() throws Exception{
        // given
        NumberGenerator numberGenerator = new FixNumberGenerator(3);
        MoveStrategy moveStrategy = new RandomMoveStrategy(numberGenerator);

        // when
        boolean result = moveStrategy.canMove();

        // then
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("랜덤 값이 9면 이동할 수 있다.")
    void trueWhenRandomNumberIsNine() throws Exception{
        // given
        NumberGenerator numberGenerator = new FixNumberGenerator(9);
        MoveStrategy moveStrategy = new RandomMoveStrategy(numberGenerator);

        // when
        boolean result = moveStrategy.canMove();

        // then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("랜덤 값이 0이면 이동할 수 없다.")
    void trueWhenRandomNumberIsZero() throws Exception{
        // given
        NumberGenerator numberGenerator = new FixNumberGenerator(0);
        MoveStrategy moveStrategy = new RandomMoveStrategy(numberGenerator);

        // when
        boolean result = moveStrategy.canMove();

        // then
        assertThat(result).isFalse();
    }


}