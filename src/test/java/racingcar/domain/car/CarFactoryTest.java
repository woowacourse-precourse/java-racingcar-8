package racingcar.domain.car;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarFactoryTest {

    @Test
    @DisplayName("이름 리스트 목록으로 자동차 리스트를 생성한다")
    void shouldCreateCarListFromCommaSeparatedNames() {
        List<Car> cars = new CarFactory().fromCarNames(List.of("pobi", "woni", "jun"));
        assertThat(cars).hasSize(3);
        assertThat(cars).extracting(Car::getName).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("잘못된 이름이 포함되면 예외를 발생시킨다")
    void shouldThrowExceptionWhenInvalidNameIncluded() {
        assertThatThrownBy(() -> new CarFactory().fromCarNames(List.of("pobi", "", "jun")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}