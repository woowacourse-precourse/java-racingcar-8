package racingcar;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.ValueSources;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {
    @ParameterizedTest
    @ValueSource(ints = {4,5,6,7,8,9})
    public void testGoForwardWhenOverFour(int nums) {
        var testCar = new Car("test");
        testCar.goForward(nums);

        assertThat(testCar)
                .extracting("dist")
                .isEqualTo(1);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3})
    public void testStayWhenLeseThenFour(int nums) {
        var testCar = new Car("test");
        testCar.goForward(nums);

        assertThat(testCar)
                .extracting("dist")
                .isEqualTo(0);
    }

    @Test
    public void testStatusString() {
        var testCar = new Car("test");
        testCar.goForward(3);

        assertThat(testCar.statusString())
                .isEqualTo("test : ");

        testCar.goForward(6);
        assertThat(testCar.statusString())
                .isEqualTo("test : -");

        testCar.goForward(6);
        assertThat(testCar.statusString())
                .isEqualTo("test : --");
    }
}
