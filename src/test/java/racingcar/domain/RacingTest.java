package racingcar.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class RacingTest {

    @Test
    void 객체_복사_확인() {
        Racing racing = new Racing(1, List.of(new Car("유어진")));
        Racing clone = racing.selfClone();

        Car car = racing.getCars().getFirst();
        Car cloneCar = clone.getCars().getFirst();

        boolean isEqual = car == cloneCar;

        assertThat(isEqual)
                .isEqualTo(false);
    }

    @Test
    void 턴_경과() {
        Racing racing = new Racing(1, List.of(new Car("유어진")));
        racing.completeTurn();

        assertThat(racing.getNowTurn())
                .isEqualTo(1);
    }

    @Test
    void 턴_종료() {
        Racing racing = new Racing(1, List.of(new Car("유어진")));
        racing.completeTurn();

        assertThat(racing.isProgress())
                .isEqualTo(false);
    }

    @Test
    void 객체_복사_필드증감_확인() {
        Racing racing = new Racing(2, List.of(new Car("유어진")));
        racing.completeTurn();
        System.out.println(racing.getNowTurn());
        Racing clone = racing.selfClone();


        assertThat(clone.getNowTurn())
                .isEqualTo(1);
    }
}