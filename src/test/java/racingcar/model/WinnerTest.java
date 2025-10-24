package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class WinnerTest {
    @Test
    @DisplayName("단일 우승자 결정하기")
    public void chooseWinner() {
        List<Car> cars = new ArrayList<>();
        Car a = new Car("pobi");
        Car b = new Car("woni");
        a.moveOrPause(3);
        b.moveOrPause(4);

        cars.add(a);
        cars.add(b);
        Winner w = new Winner(cars);

        assertThat(w.decide()).isEqualTo("woni");

    }
}
