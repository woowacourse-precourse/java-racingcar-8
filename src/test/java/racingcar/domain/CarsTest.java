package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.dto.CarStatusDto;

public class CarsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 최대_포지션_값을_가진_자동차들_우승자로_선정하기() {
        String inputText = "막스,리구,인규";

        Cars cars = Cars.from(inputText);

        Assertions.assertRandomNumberInRangeTest(
                cars::tryMoveAll,
                MOVING_FORWARD, STOP, STOP
        );

        assertThat(cars.findWinners())
                .extracting(winner -> winner)
                .containsExactly("막스");
    }

    @Test
    void 자동차들_이동_시도() {
        String inputText = "막스,리구,인규";

        Cars cars = Cars.from(inputText);

        Assertions.assertRandomNumberInRangeTest(
                cars::tryMoveAll,
                MOVING_FORWARD, MOVING_FORWARD, STOP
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
