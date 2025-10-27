package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CarTest {

    @Nested
    @DisplayName("가속 테스트")
    class AccelerationTest {

        @ParameterizedTest(name = "입력: \"{0}\" -> 예상 최소값: {1}")
        @DisplayName("충분히 큰 시도 후 정상적으로 거리 이동 여부 테스트")
        @CsvSource({
            "1000000,0",
            "10000,0"
        })
        void tryAccelerateWithLargeTrial(int providedTrials, int expectedMinium) {
            Car car = new Car("Poni");
            while (providedTrials > 0) {
                car.tryAccelerate();
                providedTrials--;
            }
            assertThat(car.getCurrentDistance()).isGreaterThan(expectedMinium);
        }
    }

    @Nested
    @DisplayName("입력된 차량 이름 게터 테스트")
    class GettingCarNameTest {

        @ParameterizedTest(name = "입력: \"{0}\" -> 기대값: {1}")
        @DisplayName("차 드라이버 이름 게터 테스트")
        @CsvSource({
            "'pobi','pobi'",
            "'nick', 'nick'",
            "'bob','bob'"
        })
        void gettingDriverNameTest(String providedName, String expectedName) {
            Car car = new Car(providedName);

            assertThat(car.getDriverName()).isEqualTo(expectedName);
        }
    }

}