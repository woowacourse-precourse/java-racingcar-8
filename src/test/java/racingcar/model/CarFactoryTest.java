package racingcar.model;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class CarFactoryTest {

    @Test
    public void 차공장에서_차가_정상_생성() {
        RacingRequest request = new RacingRequest("유어진,오찬욱", "12");
        List<Car> carList = CarFactory.createCars(request);

        assertThat(carList)
                .hasSize(2)
                .isEqualTo(List.of(new Car("유어진"), new Car("오찬욱")));
    }
}