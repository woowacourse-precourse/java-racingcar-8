package racingcar;

import org.junit.jupiter.api.RepeatedTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class RandomNumberGeneratorTest {

    @RepeatedTest(50)
    void 랜덤값은_0부터_9사이여야_한다() {
        int value = camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9);
        assertThat(value).isBetween(0, 9);
    }
}
