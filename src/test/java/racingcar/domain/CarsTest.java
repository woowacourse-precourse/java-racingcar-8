package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CarsTest {

    @Test
    @DisplayName("여러 Car를 모아 Cars.of 로 생성할 수 있다")
    void createCars() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");

        Cars cars = Cars.of(List.of(pobi, jun));

        assertThat(cars.values())
                .containsExactly(pobi, jun);
    }

    @Test
    @DisplayName("Cars.values()는 불변 리스트를 반환한다")
    void valuesIsUnmodifiable() {
        Cars cars = Cars.of(List.of(new Car("pobi")));

        assertThatThrownBy(() -> cars.values().add(new Car("woni")))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("빈 Cars 객체를 만들 수 있다")
    void createEmptyCars() {
        Cars empty = Cars.empty();

        assertThat(empty.values()).isEmpty();
    }
}
