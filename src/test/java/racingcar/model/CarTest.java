package racingcar.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CarTest {
    @Test
    void 이름이_5자를_초과할_경우_예외를_던진다() {
        String name = "abcdef";

        Assertions.assertThrows(IllegalArgumentException.class, () -> Car.fromName(name));
    }

    @Test
    void 이름이_비어_있을_경우_예외를_던진다() {
        String name = " ";

        Assertions.assertThrows(IllegalArgumentException.class, () -> Car.fromName(name));
    }

    @Test
    void 정상적인_이름의_경우_정상적으로_통과한다(){
        String name = "james";

        Assertions.assertDoesNotThrow(() -> Car.fromName(name));
    }
}
