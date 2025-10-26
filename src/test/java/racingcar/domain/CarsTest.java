package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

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
}
