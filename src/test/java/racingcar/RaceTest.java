package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.car.TestCar;

import java.util.List;

public class RaceTest {
    private TestCar car_1, car_2;
    private MockCliWriter writer;
    private Race race;

    /**
     * shouldMove가 false이기 때문에 레이스 도중 움직이지 않는다.
     */
    @BeforeEach
    void setup() {
        writer = new MockCliWriter();
        car_1 = new TestCar("woni", 0, false);
        car_2 = new TestCar("pobi", 0, false);
        race = Race.builder()
                .addCars(List.of(car_1, car_2))
                .setWriter(writer)
                .setTryCount(2)
                .build();
    }
    @Test
    void 레이스_종료사_결과가_출력된다() {
        car_1.setPosition(5);
        car_2.setPosition(2);
        race.start();
        WriterAssertions.assertThat(writer).printedRaceResult(List.of("woni"));
    }

    @Test
    void tryCount만큼_각_차량이_움직일_수_있는_기회를_부여한다() {
        race.start();
        Assertions.assertThat(car_1.getCalledTimesOfRun()).isEqualTo(2);
        Assertions.assertThat(car_2.getCalledTimesOfRun()).isEqualTo(2);
    }

    @Test
    void 매_진행_상황마다_각_차량_상황을_출력한다() {
        race.start();
        WriterAssertions.assertThat(writer)
                .printRaceProgressCalledTimes(2);
    }
}
