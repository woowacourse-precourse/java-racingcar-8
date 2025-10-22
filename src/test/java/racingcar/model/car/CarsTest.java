package racingcar.model.car;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class CarsTest {
    @Test
    void 자동차_목록이_비어_있다면_예외가_발생한다() {
        // given
        List<Car> emptyCollection = List.of();

        // when & then
        assertThatThrownBy(() -> new Cars(emptyCollection))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
