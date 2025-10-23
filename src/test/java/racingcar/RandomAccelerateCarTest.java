package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.car.RandomAccelerateCar;

import static camp.nextstep.edu.missionutils.test.Assertions.*;

public class RandomAccelerateCarTest {
    private RandomAccelerateCar randomAccelerateCar;

    @BeforeEach
    void setUp() {
        randomAccelerateCar = RandomAccelerateCar.create("pobi");
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    void ACCELERATION_THRESHOLD_이상의_값이_나오면_accelerate한다(int value) {
        assertRandomNumberInRangeTest(() -> assertAccelerate(randomAccelerateCar, () -> randomAccelerateCar.run()), value);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    void ACCELERATION_THRESHOLD_미만의_값이_나오면_아무것도_하지_않는다(int value) {
        assertRandomNumberInRangeTest(() -> assertNotMove(randomAccelerateCar, () -> randomAccelerateCar.run()), value);
    }

    private static void assertAccelerate(RandomAccelerateCar randomAccelerateCar, Executable executable) {
        int initialPos = randomAccelerateCar.getPosition();
        Assertions.assertThatCode(executable::execute).doesNotThrowAnyException();
        int currentPos = randomAccelerateCar.getPosition();
        Assertions.assertThat(currentPos).isEqualTo(initialPos + 1);
    }

    private static void assertNotMove(RandomAccelerateCar randomAccelerateCar, Executable executable) {
        int initialPos = randomAccelerateCar.getPosition();
        Assertions.assertThatCode(executable::execute).doesNotThrowAnyException();
        int currentPos = randomAccelerateCar.getPosition();
        Assertions.assertThat(currentPos).isEqualTo(initialPos);
    }
}
