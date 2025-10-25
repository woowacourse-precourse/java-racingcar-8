package racingcar.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RacingWinnersTest {

    @Test
    @DisplayName("from()을 이용하면 경주에 참여한 Cars 가 주어지면 이를 바탕으로 RacingWinners가 정상 생성 된다.")
    void fromTest() {

        Car car1 = new Car("pobi", 3);
        Car car2 = new Car("woni", 3);
        Car car3 = new Car("wowow", 1);

        List<Car> carsList = List.of(car1, car2, car3);
        Cars cars = new Cars(carsList);

        RacingWinners racingWinners = RacingWinners.from(cars);

        assertEquals(racingWinners.getWinnerCount(), 2);
        assertEquals(racingWinners.toString(), "pobi, woni");
    }
}