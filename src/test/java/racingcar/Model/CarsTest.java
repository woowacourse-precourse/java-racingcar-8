package racingcar.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarsTest {
    private Cars cars;

    @BeforeEach
    void setUp() {
        cars = new Cars(List.of("Car1", "Car2", "Car3"));
    }

    @Test
    void Cars_GetAllPositionsTest() {
        List<Integer> expectedPositions = List.of(0, 0, 0);
        List<Integer> actualPositions = cars.getAllPositions();
        assertEquals(expectedPositions, actualPositions);
    }

    @Test
    void Cars_GetWinnersTest() {
        List<String> expectedWinners = List.of("Car1", "Car2", "Car3");
        List<String> actualWinners = cars.getWinners();
        assertEquals(expectedWinners, actualWinners);
    }

    @Test
    void Cars_TryMoveAllTest() {
        List<Integer> randomNumbers = List.of(5, 3, 4);
        cars.tryMoveAll(randomNumbers);

        List<Integer> expectedPositions = List.of(1, 0, 1);
        List<Integer> actualPositions = cars.getAllPositions();
        assertEquals(expectedPositions, actualPositions);
    }

    @Test
    void Cars_getAllStatesTest() {
        List<CarState> expectedStates = List.of(
                new CarState("Car1", 0),
                new CarState("Car2", 0),
                new CarState("Car3", 0)
        );
        List<CarState> actualStates = cars.getAllStates();
        assertEquals(expectedStates.size(), actualStates.size());
        for (int i = 0; i < expectedStates.size(); i++) {
            assertEquals(expectedStates.get(i).getName(), actualStates.get(i).getName());
            assertEquals(expectedStates.get(i).getPosition(), actualStates.get(i).getPosition());
        }
    }
}
