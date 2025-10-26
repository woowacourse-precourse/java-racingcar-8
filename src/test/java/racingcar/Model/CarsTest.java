package racingcar.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarsTest {
    private Cars cars;

    @BeforeEach
    void setUp() {
        Car car1 = new Car("Car1");
        Car car2 = new Car("Car2");
        Car car3 = new Car("Car3");
        cars = new Cars(List.of(car1, car2, car3));
    }

    @Test
    void Cars_GetAllPositionsTest() {
        List<Integer> expectedPositions = List.of(0, 0, 0);
        List<Integer> actualPositions = cars.getAllPositions();
        assertEquals(expectedPositions, actualPositions);
    }
}
