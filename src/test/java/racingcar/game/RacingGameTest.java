package racingcar.game;


import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;
import racingcar.dto.RoundResultDto;
import racingcar.util.FixedNumberGenerator;
import racingcar.util.RandomNumberGenerator;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingGameTest {
    @Test
    void 다섯번_시도_모두_이동() {
        Cars cars = Cars.from(List.of("pobi", "woni", "jun"));
        RandomNumberGenerator fixedNumber = new FixedNumberGenerator(5);
        RacingGame racingGame = new RacingGame(cars, fixedNumber);

        List<RoundResultDto> results = racingGame.go(5);
        assertThat(results).hasSize(5);
        for (int i = 0; i < 3; i++) {
            assertThat(cars.getCars().get(i).getPosition()).isEqualTo(5);
        }
    }
}