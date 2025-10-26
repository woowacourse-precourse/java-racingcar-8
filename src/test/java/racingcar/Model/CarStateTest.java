package racingcar.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarStateTest {
    CarState carState;

    @BeforeEach
    void setUp() {
        carState = new CarState("TestCar", 3);
    }

    @Test
    void CarState_GetNameTest() {
        String expectedName = "TestCar";
        String actualName = carState.getName();
        assertEquals(expectedName, actualName);
    }

    @Test
    void CarState_GetPositionTest() {
        Integer expectedPosition = 3;
        Integer actualPosition = carState.getPosition();
        assertEquals(expectedPosition, actualPosition);
    }
}
