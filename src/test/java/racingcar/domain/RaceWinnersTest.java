package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class RaceWinnersTest {
    @Test
    void 객체_생성_확인() {
        Cars cars = new Cars(List.of(new Car("pobi", 2), new Car("woni", 2), new Car("jun", 0)));
        RaceWinners raceWinners = cars.getRaceWinners();
        assertThat(raceWinners.getWinners().size()).isEqualTo(2);
    }

}
