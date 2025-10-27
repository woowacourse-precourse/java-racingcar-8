package racingcar.service;

import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.Record;

import java.util.ArrayList;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class RacingServiceTest {

    private final RacingService racingService = new RacingService();

    @Test
    void 라운드마다_점수를_누적한다() {
        int round = 2;
        List<Car> cars = new ArrayList<>();

        Car pobi = Car.of("pobi");
        Car woni = Car.of("woni");
        cars.add(pobi);
        cars.add(woni);

        assertRandomNumberInRangeTest(() -> {
            List<Record> records = racingService.start(round, cars);

            assertThat(records).hasSize(round);
            assertThat(records.get(0).getScore().get(cars.get(0))).isEqualTo(1);
            assertThat(records.get(0).getScore().get(cars.get(1))).isZero();
            assertThat(records.get(1).getScore().get(cars.get(0))).isEqualTo(2);
            assertThat(records.get(1).getScore().get(cars.get(1))).isEqualTo(1);
        }, 4, 3, 5, 5);
    }

    @Test
    void 최고점수를_가진_우승자가_한_대다() {
        Car pobi = Car.of("pobi");
        Car woni = Car.of("woni");

        Record record = Record.of();
        record.addScore(pobi, 10);
        record.addScore(woni, 2);

        List<String> winners = racingService.getWinners(record);

        assertThat(winners.size()).isEqualTo(1);
        assertThat(winners).containsExactlyInAnyOrder("pobi");
    }

    @Test
    void 최고점수를_가진_우승자가_여러_대다() {
        Record record = Record.of();
        Car pobi = Car.of("pobi");
        Car woni = Car.of("woni");
        Car huni = Car.of("huni");

        record.addScore(pobi, 2);
        record.addScore(woni, 2);
        record.addScore(huni, 1);

        List<String> winners = racingService.getWinners(record);

        assertThat(winners.size()).isEqualTo(2);
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }
}
