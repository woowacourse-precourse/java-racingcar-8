package racingcar.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CarsTest {

    @Test
    void 가장_많이_이동한_자동차_이름_리스트를_반환한다() {
        Car pobiCar = new Car("pobi");
        Car woniCar = new Car("woni");
        Car junCar = new Car("jun");

        pobiCar.addMove(5);
        pobiCar.addMove(5);
        woniCar.addMove(5);
        woniCar.addMove(5);
        List<Car> carList = List.of(pobiCar, woniCar, junCar);
        Cars cars = new Cars(carList);

        List<String> winner = cars.findWinners();

        Assertions.assertThat(winner).containsExactly("pobi", "woni");
    }
}
