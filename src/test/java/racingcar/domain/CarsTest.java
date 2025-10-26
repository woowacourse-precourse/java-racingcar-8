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

    @Test
    void 자동차_여러대_이동_테스트() {
        String carNamesInput = "pobi,woni,jun";
        Cars cars = new Cars(carNamesInput);

        cars.moveAllCars();

        List<Car> carList = cars.getCarList();
        for (Car car : carList) {
            assertThat(car.getPosition()).isBetween(0, 1);
        }
    }

    @Test
    void 우승자_한명인_경우() {
        String carNamesInput = "pobi,woni,jun";
        Cars cars = new Cars(carNamesInput);
        List<Car> carList = cars.getCarList();
        carList.get(0).move(4);

        List<String> winners = cars.findWinners();

        assertThat(winners).hasSize(1);
        assertThat(winners).contains("pobi");
    }

    @Test
    void 우승자가_여러명인_경우() {
        String carNamesInput = "pobi,woni,jun";
        Cars cars = new Cars(carNamesInput);
        List<Car> carList = cars.getCarList();
        carList.get(0).move(4);
        carList.get(1).move(4);

        List<String> winners = cars.findWinners();

        assertThat(winners).hasSize(2);
        assertThat(winners).contains("pobi", "woni");
    }

    @Test
    void 한_대의_자동차만_있을_경우_그_자동차가_우승자() {
        String carNamesInput = "pobi";
        Cars cars = new Cars(carNamesInput);

        cars.moveAllCars();

        List<String> winners = cars.findWinners();
        assertThat(winners).hasSize(1);
        assertThat(winners).contains("pobi");
    }
}
