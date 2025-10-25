package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.car.Car;
import racingcar.car.TestCar;

import java.util.List;

public class RaceBuilderTest {
    private Car car_1, car_2;

    @BeforeEach
    void setup() {
        car_1 = new TestCar("woni", 0, false);
        car_2 = new TestCar("pobi", 0, false);
    }
    @Test
    void writer_등록을_안했다면_예외가_발생한다() {
        Assertions.assertThatThrownBy(() -> Race.builder()
                .addCars(List.of(car_1, car_2))
                .setTryCount(1)
                .build()
        ).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void 자동차를_2대_이상_등록_했다면_예외가_발생한다() {
        Assertions.assertThatThrownBy(() -> Race.builder()
                .addCars(List.of(car_1))
                .setWriter(new MockCliWriter())
                .setTryCount(1)
                .build()
        ).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void tryCount를_지정하지_않았다면_예외가_발생한다() {
        Assertions.assertThatThrownBy(() -> Race.builder()
                .addCars(List.of(car_1, car_2))
                .setWriter(new MockCliWriter())
                .build()
        ).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void 동일_이름의_자동차가_등록되었다면_예외가_발생한다() {
        Car car_3 = new TestCar("woni", 0, false);
        Assertions.assertThatThrownBy(() -> Race.builder()
                .addCars(List.of(car_1, car_2, car_3))
        ).isInstanceOf(IllegalArgumentException.class);
    }
}
