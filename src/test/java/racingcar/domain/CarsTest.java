package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CarsTest {
    @Test
    void 차이름들로_차리스트_생성() {
        Cars cars = Cars.from(List.of("pobi", "woni", "jun"));
        assertThat(cars.getCars()).hasSize(3);
    }

    @Test
    void 빈이름리스트_예외처리() {
        assertThatThrownBy(() -> Cars.from(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("차 이름은 1개 이상이어야 합니다.");
    }

    @Test
    void 차이름_중복_예외처리() {
        assertThatThrownBy(() -> Cars.from(List.of("pobi", "pobi")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("차 이름은 중복될 수 없습니다.");
    }

    @Test
    void 모든차_조건대로_이동() {
        Cars cars = Cars.from(List.of("pobi", "woni", "jun"));
        cars.moveAll(List.of(true, false, true));

        assertThat(cars.getCars().get(0).getPosition()).isEqualTo(1);
        assertThat(cars.getCars().get(1).getPosition()).isEqualTo(0);
        assertThat(cars.getCars().get(2).getPosition()).isEqualTo(1);
    }

    @Test
    void 우승자_반환() {
        Cars cars = Cars.from(List.of("pobi", "woni", "jun"));
        cars.moveAll(List.of(true, false, true));
        assertThat(cars.getWinnerNames()).containsExactly("pobi", "jun");
    }
}