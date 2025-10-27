package racingcar.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigInteger;

import static org.assertj.core.api.Assertions.assertThat;

class CarPositionTest {

    @Test
    void 기본_생성자로_생성하면_위치가_0이다() {
        CarPosition position = new CarPosition();

        assertThat(position.position()).isEqualTo(BigInteger.ZERO);
    }

    @ParameterizedTest
    @CsvSource({"0", "5", "1000000"})
    void 특정_위치로_생성할_수_있다(String value) {
        BigInteger expectedPosition = new BigInteger(value);

        CarPosition position = new CarPosition(expectedPosition);

        assertThat(position.position()).isEqualTo(expectedPosition);
    }

    @Test
    void 음수_위치로_생성하면_0으로_설정된다() {
        BigInteger negativePosition = new BigInteger("-1");

        CarPosition position = new CarPosition(negativePosition);

        assertThat(position.position()).isEqualTo(BigInteger.ZERO);
    }
}