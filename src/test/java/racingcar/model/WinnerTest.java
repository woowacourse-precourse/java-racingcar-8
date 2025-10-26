package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinnerTest {
    @Test
    @DisplayName("단일 우승자 결정하기")
    public void chooseWinner() {
        List<Car> cars = new ArrayList<>();
        Car a = new Car("pobi");
        Car b = new Car("woni");
        NumberGenerator c = new FakeNumber(List.of(3, 4));
        a.moveOrPause(c);
        b.moveOrPause(c);

        cars.add(a);
        cars.add(b);
        Winner w = new Winner(cars);

        List<String> winner = w.decide();
        assertThat(winner.get(0)).isEqualTo("woni");
    }

    @Test
    @DisplayName("공동 우승자 결정하기")
    public void chooseManyWinner() {
        List<Car> cars = new ArrayList<>();
        Car a = new Car("pobi");
        Car b = new Car("woni");
        Car c = new Car("jun");
        NumberGenerator d = new FakeNumber(List.of(3, 4, 4));

        a.moveOrPause(d);
        b.moveOrPause(d);
        c.moveOrPause(d);

        cars.add(a);
        cars.add(b);
        cars.add(c);
        Winner w = new Winner(cars);

        List<String> winners = w.decide();

        assertThat(winners).hasSize(2);
        assertThat(winners).containsExactlyInAnyOrder("woni", "jun");
    }
}
