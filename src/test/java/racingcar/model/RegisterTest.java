package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Register")
class RegisterTest {

    @Test
    @DisplayName("자동차 이름 리스트로 자동차 객체 리스트를 생성한다")
    void createCars() {
        // given
        List<String> carNames = List.of("pobi", "woni", "jun");
        Register register = new Register(carNames);

        // when
        List<Car> cars = register.createCars();

        // then
        assertThat(cars)
                .extracting("name")
                .containsExactly("pobi", "woni", "jun");
    }
}
