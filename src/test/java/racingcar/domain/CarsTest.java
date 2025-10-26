package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.util.ErrorMessage.*;

class CarsTest {

    @Test
    void 자동차_여러_대_생성_테스트() {
        String carNamesInput = "pobi,woni,jun";

        Cars cars = new Cars(carNamesInput);

        List<Car> carList = cars.getCarList();
        assertThat(carList).hasSize(3);
        assertThat(carList.get(0).getName()).isEqualTo("pobi");
        assertThat(carList.get(1).getName()).isEqualTo("woni");
        assertThat(carList.get(2).getName()).isEqualTo("jun");
    }

    @Test
    void 자동차_한_대_생성() {
        String carNamesInput = "pobi";

        Cars cars = new Cars(carNamesInput);

        List<Car> carList = cars.getCarList();
        assertThat(carList).hasSize(1);
        assertThat(carList.get(0).getName()).isEqualTo("pobi");
    }

    @Test
    void 중복된_자동차가_있으면_예외() {
        String carNamesInput = "pobi,woni,pobi";

        assertThatThrownBy(() -> new Cars(carNamesInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(DUPLICATE_NAME.getMessage());
    }

    @Test
    void 잘못된_자동차_이름이_있으면_예외() {
        String carNamesInput = "pobi,toolong";

        assertThatThrownBy(() -> new Cars(carNamesInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NAME_TOO_LONG.getMessage());
    }

    @Test
    void 빈_자동차_이름이_있으면_예외() {
        String carNamesInput = "pobi,   ,woni";
        assertThatThrownBy(() -> new Cars(carNamesInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NAME_IS_BLANK.getMessage());
    }
}
