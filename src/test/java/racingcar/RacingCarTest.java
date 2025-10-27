package racingcar;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Field;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class RacingCarTest {
    private RacingCar car;

    @BeforeEach
    void setUp() {
        car = new RacingCar("pobi");
    }
    @Test
    void 생성자_테스트() {
        assertEquals("pobi", car.getName());
        assertEquals(0, car.getCnt());
        assertEquals(0, car.getDice());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    void dice_작을때_이동하지_않음(int dice) throws Exception {
        setPrivateInt(car, "dice", dice);

        int before = car.getCnt();
        car.move();
        int after = car.getCnt();

        assertEquals(before, after, "dice < 4 인 경우 cnt는 그대로여야 함");
    }

    @ParameterizedTest(name = "dice={0} → 이동해서 cnt+1")
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    void dice_클때_이동함(int dice) throws Exception {
        setPrivateInt(car, "dice", dice);

        int before = car.getCnt();
        car.move();
        int after = car.getCnt();

        assertEquals(before + 1, after, "dice ≥ 4 인 경우 cnt는 1 증가해야 함");
    }

    private static void setPrivateInt(Object target, String fieldName, int value) throws Exception {
        Field field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.setInt(target, value);
    }

}
