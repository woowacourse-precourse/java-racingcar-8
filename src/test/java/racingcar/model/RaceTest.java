package racingcar.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RaceTest {

    @Test
    void 시도횟수_1미만_예외() {
        List<Car> cars = List.of(new Car("부릉이"), new Car("따릉이"));
        assertThatThrownBy(() -> new Race(new Cars(cars), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는 1 이상이어야 합니다");
    }

    @Test
    void 라운드_진행시_자동차_이동() {
        List<Car> cars = List.of(new Car("부릉이"), new Car("따릉이"));
        Race race = new Race(new Cars(cars), 1);

        List<Car> result = race.playRound();

        assertThat(result).hasSize(2);
    }
}
