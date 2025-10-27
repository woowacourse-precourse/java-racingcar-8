package racingcar.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

public class CarRepositoryTest {

    private CarRepository carRepository;

    @BeforeEach
    void setUp() {
        carRepository = new CarRepository();
    }

    @Test
    @DisplayName("차 저장 테스트")
    void saveCarTest() {
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"), new Car("jun"));
        carRepository.saveAll(cars);

        assertThat(carRepository.findAll())
                .extracting(Car::getName)
                .containsExactly("pobi", "woni", "jun");
    }
}
