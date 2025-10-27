package racingcar.util;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class MoveCheckerTest {
    @Test
    void 전진_불가능_테스트() {
        //given
        int number = 3;

        //when
        boolean result = MoveChecker.canMove(number);

        //then
        assertThat(result).isFalse();
    }

    @Test
    void 전진_가능_테스트() {
        //given
        int number = 5;

        //when
        boolean result = MoveChecker.canMove(number);

        //then
        assertThat(result).isTrue();
    }
}
