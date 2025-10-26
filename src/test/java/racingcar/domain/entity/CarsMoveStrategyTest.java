package racingcar.domain.entity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import org.junit.jupiter.api.Test;
import racingcar.domain.policy.MoveStrategy;

public class CarsMoveStrategyTest {

    @Test
    void moveAll_항상_전진() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni"));
        MoveStrategy alwaysTrue = c -> true;

        cars.moveAll(alwaysTrue);

        assertThat(cars.asUnmodifiableList()).allMatch(car -> car.getPosition() == 1);
    }

    @Test
    void moveAll_항상_정지() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni"));
        MoveStrategy alwaysFalse = c -> false;

        cars.moveAll(alwaysFalse);

        assertThat(cars.asUnmodifiableList()).allMatch(car -> car.getPosition() == 0);
    }

    @Test
    void moveAll_null_예외() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni"));
        assertThrows(NullPointerException.class, () -> cars.moveAll((MoveStrategy) null));
    }
}
