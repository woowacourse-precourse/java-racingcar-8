package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class CarTest {
    private static Car car;
    private String testName = "faker";

    @BeforeEach
    void setUp() {
        car = CarFactory.createCar(testName);
    }

    @Test
    void 객체_생성_시_이름과_이동거리_초기화() {
        assertThat(car.getName()).isEqualTo(testName);
        assertThat(car.getMoveDistance()).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    void 랜덤_4이상_전진(int randomNumber) {
        assertRandomNumberInRangeTest(
                () -> {
                    car.move();
                    assertThat(car.getMoveDistance()).isEqualTo(1);
                },
                randomNumber
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    void 랜덤값_4미만_정지(int randomNumber) {
        assertRandomNumberInRangeTest(
                () -> {
                    car.move();
                    assertThat(car.getMoveDistance()).isEqualTo(0);
                },
                randomNumber
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6})
    void 반복_전진_거리누적(int randomNumber) {
        assertRandomNumberInRangeTest(
                () -> {
                    car.move();
                    car.move();
                    car.move();
                    assertThat(car.getMoveDistance()).isEqualTo(3);
                },
                randomNumber, randomNumber, randomNumber
        );
    }
}