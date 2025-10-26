package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.dto.CarStatusDto;

public class CarsTest {

    @Test
    void 자동차들_이동_시도() {
        Cars cars = Cars.from("막스,리구,인규");

        Assertions.assertRandomNumberInRangeTest(
                cars::tryMoveAll,
                4, 5, 2
        );

        assertThat(cars.getCarStatuses())
                .extracting(CarStatusDto::position)
                .containsExactly(1, 1, 0);
    }

    @Test
    void 자동차들의_이름을_쉼표로_구분하기() {
        String inputText = "막스,리구,인규";

        Cars cars = Cars.from(inputText);

        assertThat(cars.getCarStatuses().size()).isEqualTo(3);
        assertThat(cars.getCarStatuses())
                .extracting(CarStatusDto::name)
                .containsExactly("막스", "리구", "인규");
    }

    @Test
    void 이름_앞_뒤_공백_제거() {
        String inputText = "  막스   ,인규 ,     리구";

        Cars cars = Cars.from(inputText);

        assertThat(cars.getCarStatuses())
                .extracting(CarStatusDto::name)
                .containsExactly("막스", "인규", "리구");
    }

    @Test
    void 입력_값이_null_이면_예외_발생() {
        String inputText = null;

        assertThatThrownBy(() -> Cars.from(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_중복되면_예외_발생() {
        String inputText = "막스,리구,막스";

        assertThatThrownBy(() -> Cars.from(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
