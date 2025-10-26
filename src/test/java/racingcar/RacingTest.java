package racingcar;

import static org.assertj.core.api.Assertions.assertThat;


import org.junit.jupiter.api.Test;

class RacingTest {



    @Test

    void stepTest() {

        for (int i=0; i<100; i++){
            assertThat(Racing.step()).isLessThanOrEqualTo(1);
        }

    }

}