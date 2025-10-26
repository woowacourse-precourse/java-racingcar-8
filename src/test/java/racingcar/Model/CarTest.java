package racingcar.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarTest {
    private Car car;

    @BeforeEach
    void setUp() {
        car = new Car("TestCar");
    }

    @Test
    void Car_GetNameTest() {
        String expectedName = "TestCar";
        String actualName = car.getName();
        assertEquals(expectedName, actualName);
    }

    @Test
    void Car_InitialPositionTest() {
        int expectedPosition = 0;
        int actualPosition = car.getCurrentPosition();
        assertEquals(expectedPosition, actualPosition);
    }
}
