package racingcar.model.car;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class CarsTest {
    @Test
    void 이름_목록으로부터_자동차_목록을_생성한다() {
        // given
        String name1 = "carA";
        String name2 = "carB";
        List<String> names = List.of(name1, name2);

        // when
        Cars cars = Cars.from(names);

        // then
        long carCount = cars.stream().count();
        assertThat(carCount).isEqualTo(names.size());
    }

    @Test
    void 자동차_목록이_비어_있다면_예외가_발생한다() {
        // given
        List<Car> emptyCollection = List.of();

        // when & then
        assertThatThrownBy(() -> new Cars(emptyCollection))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
