package racingcar;

import static java.util.Arrays.stream;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.OptionalInt;
import org.junit.jupiter.api.Test;

class ProgressionTest {


    @Test
    void progressTest() {

        int[][] stepSum = Progression.progress(5,2);
        OptionalInt maxS = stream(stepSum)
                .filter(arr -> arr != null)
                .flatMapToInt(Arrays::stream)
                .max();

        assertThat(maxS.getAsInt()).isLessThanOrEqualTo(5);

    }
}
