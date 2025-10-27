package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class PrepareCarsTest {

    private final RacingGameService service = new RacingGameServiceImpl();

    @Test
    @DisplayName("이름 목록을 받아 동일 순서로 Car를 생성하고 Cars로 감싼다")
    void createCarsFromNames() {
        List<String> names = List.of("pobi", "woni", "jun");

        Cars cars = service.prepareCars(names);

        assertThat(cars.values())
                .hasSize(3)
                .extracting(Car::name)
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("반환된 Cars.values()는 불변 리스트여야 한다")
    void returnedListIsUnmodifiable() {
        Cars cars = service.prepareCars(List.of("pobi"));
        assertThatThrownBy(() -> cars.values().add(new Car("x")))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("null 입력은 허용하지 않는다")
    void nullInputNotAllowed() {
        assertThatThrownBy(() -> service.prepareCars(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 리스트 입력은 허용하지 않는다")
    void emptyInputNotAllowed() {
        assertThatThrownBy(() -> service.prepareCars(List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
