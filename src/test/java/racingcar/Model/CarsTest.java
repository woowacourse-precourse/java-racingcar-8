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

        car1.tryMove(3);
        car2.tryMove(4);
        car3.tryMove(5);
        car3.tryMove(4);

        cars = new Cars(List.of(car1, car2, car3));
    }

    @Test
    void Cars_GetAllPositionsTest() {
        List<Integer> expectedPositions = List.of(0, 1, 2);
        List<Integer> actualPositions = cars.getAllPositions();
        assertEquals(expectedPositions, actualPositions);
    }

    @Test
    void Cars_GetWinnersTest() {
        List<String> expectedWinners = List.of("Car3");
        List<String> actualWinners = cars.getWinners().stream()
            .map(Car::getName)
            .toList();
        assertEquals(expectedWinners, actualWinners);
    }

    @Test
    void Cars_TryMoveAllTest() {
        List<Integer> randomNumbers = List.of(5, 3, 4);
        cars.tryMoveAll(randomNumbers);

        List<Integer> expectedPositions = List.of(1, 1, 3);
        List<Integer> actualPositions = cars.getAllPositions();
        assertEquals(expectedPositions, actualPositions);
    }
}
