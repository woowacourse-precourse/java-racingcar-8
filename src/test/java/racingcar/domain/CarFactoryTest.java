package racingcar.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarFactoryTest {

    @Test
    @DisplayName("Car 리스트 생성에 성공한다")
    void createCarListSuccess() {
        List<String> uniqueCarNames = List.of("pobi", "woni", "jun");

        List<Car> cars = CarFactory.createCars(uniqueCarNames);

        assertNotNull(cars);
        assertEquals(3, cars.size());
    }

}