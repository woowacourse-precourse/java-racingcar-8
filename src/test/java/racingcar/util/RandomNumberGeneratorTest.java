package racingcar.util;

import org.junit.jupiter.api.RepeatedTest;

import static org.assertj.core.api.Assertions.assertThat;

public class RandomNumberGeneratorTest {
    @RepeatedTest(10)
    void 랜덤_숫자_테스트() {
        //when
        int number = RandomNumberGenerator.get();

        //then
        assertThat(number).isBetween(0, 9);
    }
}
