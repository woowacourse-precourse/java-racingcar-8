package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

public class CarsTest {
    private static int RANDOM_NUMBER_FORWARD = 4;
    private static int RANDOM_NUMBER_STOP = 0;

    @Test
    void 객체_생성_테스트() {
        Cars cars = CarsFactory.createCars("car0,car1,car2");

        assertThat(cars.getCars().size()).isEqualTo(3);
        assertThat(cars.getCars().get(0).getName()).isEqualTo("car0");
        assertThat(cars.getCars().get(1).getName()).isEqualTo("car1");
        assertThat(cars.getCars().get(2).getName()).isEqualTo("car2");
    }

    @Test
    void 차_1번_이동_테스트() {
        Cars cars = CarsFactory.createCars("faker,zeus");

        assertRandomNumberInRangeTest(
                () -> {
                    cars.moveCars(1);
                    assertThat(cars.getCars().get(0).getName()).isEqualTo("faker");
                    assertThat(cars.getCars().get(1).getName()).isEqualTo("zeus");
                    assertThat(cars.getCars().get(0).getMoveDistance()).isEqualTo(1);
                    assertThat(cars.getCars().get(1).getMoveDistance()).isEqualTo(0);
                },
                RANDOM_NUMBER_FORWARD, RANDOM_NUMBER_STOP
        );
    }

    @Test
    void 차_여러번_이동_테스트() {
        Cars cars = CarsFactory.createCars("faker,zeus");

        assertRandomNumberInRangeTest(
                () -> {
                    cars.moveCars(3);
                    assertThat(cars.getCars().get(0).getMoveDistance()).isEqualTo(2);
                    assertThat(cars.getCars().get(1).getMoveDistance()).isEqualTo(1);
                },
                RANDOM_NUMBER_FORWARD, RANDOM_NUMBER_STOP,
                RANDOM_NUMBER_FORWARD, RANDOM_NUMBER_STOP,
                RANDOM_NUMBER_STOP, RANDOM_NUMBER_FORWARD
        );
    }

    @Test
    void 우승자_1명_반환_테스트() {
        Cars cars = CarsFactory.createCars("faker,zeus");

        assertRandomNumberInRangeTest(
                () -> {
                    cars.moveCars(1);
                    List<String> winnerNames = cars.findWinnerNames();
                    assertThat(winnerNames.size()).isEqualTo(1);
                    assertThat(winnerNames.get(0)).isEqualTo("faker");
                },
                RANDOM_NUMBER_FORWARD, RANDOM_NUMBER_STOP
        );
    }

    @Test
    void 우승자_여러명_반환_테스트() {
        Cars cars = CarsFactory.createCars("faker,zeus,keria,oner");

        assertRandomNumberInRangeTest(
                () -> {
                    cars.moveCars(1);
                    List<String> winnerNames = cars.findWinnerNames();
                    assertThat(winnerNames.size()).isEqualTo(3);
                    assertThat(winnerNames).isEqualTo(
                            new ArrayList<>(Arrays.asList("faker", "zeus", "keria"))
                    );
                },
                RANDOM_NUMBER_FORWARD, RANDOM_NUMBER_FORWARD, RANDOM_NUMBER_FORWARD,
                RANDOM_NUMBER_STOP
        );
    }
}