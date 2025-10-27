package racingcar.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.controller.dto.RacingRequest;
import racingcar.service.CarFactory;

class CarFactoryTest {

    @Test
    public void 차공장에서_차가_정상_생성() {
        RacingRequest request = new RacingRequest("12", "유어진,오찬욱");
        List<Car> carList = CarFactory.createCars(request);

        assertThat(carList)
                .hasSize(2);
    }
}