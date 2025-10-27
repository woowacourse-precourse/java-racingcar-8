package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {

    @DisplayName("각 자동차에 대해 주어진 숫자 리스트를 적용해 전진 여부를 결정한다")
    @Test
    void 각_자동차_전진여부_결정() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");

        Cars cars = new Cars(List.of(pobi, jun, woni));
        cars.moveAllWith(List.of(4, 3, 9));

        assertThat(pobi.getPosition()).isEqualTo(1);
        assertThat(woni.getPosition()).isEqualTo(1);
        assertThat(jun.getPosition()).isEqualTo(0);
    }

    @DisplayName("Cars는 내부 Car 목록을 외부에서 읽을 수 있게 제공한다 (읽기 전용)")
    @Test
    void Car_목록_외부에서_읽기() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");

        Cars cars = new Cars(List.of(pobi, jun));

        List<Car> view = cars.asList();
        assertThat(view).containsExactly(pobi, jun);
    }
}