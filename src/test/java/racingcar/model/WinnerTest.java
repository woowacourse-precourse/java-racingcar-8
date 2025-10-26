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
        a.moveOrPause(3);
        b.moveOrPause(4);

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
        a.moveOrPause(3);
        b.moveOrPause(4);
        c.moveOrPause(4);

        cars.add(a);
        cars.add(b);
        cars.add(c);
        Winner w = new Winner(cars);

        List<String> winners = w.decide();

        assertThat(winners).hasSize(2);
        assertThat(winners).containsExactlyInAnyOrder("woni", "jun");
    }

    @Test
    @DisplayName("경주 참여 자동차가 1대일 때, 예외 처리")
    public void participantOnly1() {
        List<Car> cars = new ArrayList<>();
        Car a = new Car("pobi");

        cars.add(a);
        assertThatThrownBy(() -> new Winner(cars))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차는 2대 이상");
    }
}
