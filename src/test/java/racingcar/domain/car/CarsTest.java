package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.interfaces.adapter.outbound.ErrorMessages;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;


class CarsTest {
    @Test
    @DisplayName("중복이_있을_경우")
    void 중복된_이름이_있을_경우() {
        // give
        List<Car> carsData = List.of(new Car("pobi"), new Car("woni"),
                                    new Car("jun"), new Car("pobi"));

        // then
        assertThatThrownBy(() -> new Cars(carsData))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.CAR_NAME_DUPLICATE_ERROR.formatObject());
    }

}