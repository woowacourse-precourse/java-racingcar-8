package racingcar.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.util.RandomNumberImpl;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class RoundServiceTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 자동차_이동_테스트() {
        //given
        RoundService roundService = new RoundService((start,end) -> MOVING_FORWARD);
        //when
        Boolean result = roundService.randomMoveSelect();
        //then
        Assertions.assertThat(result).isEqualTo(true);
    }

    @Test
    void 자동차_멈춤_테스트() {
        //given
        RoundService roundService = new RoundService((start, end) -> STOP);
        //when
        Boolean result = roundService.randomMoveSelect();
        //then
        Assertions.assertThat(result).isEqualTo(false);
    }

    @Test
    void 자동차_이동_우테코테스트(){
        //given
        RoundService roundService = new RoundService(new RandomNumberImpl());
        //when&then
        assertRandomNumberInRangeTest(
                () -> {
                    boolean check = roundService.randomMoveSelect();
                    Assertions.assertThat(check).isEqualTo(true);
                },
                MOVING_FORWARD
        );
    }

    @Test
    void 자동차_멈춤_우테코테스트(){
        //given
        RoundService roundService = new RoundService(new RandomNumberImpl());
        //when&then
        assertRandomNumberInRangeTest(
                () -> {
                    boolean check = roundService.randomMoveSelect();
                    Assertions.assertThat(check).isEqualTo(false);
                },
                STOP
        );
    }

    @Test
    void 자동차_전진_멈춤(){
        //given
        RoundService roundService = new RoundService(new RandomNumberImpl());

        List<Car> actual = Arrays.asList(new Car("pobi"), new Car("jiho"), new Car("java"));
        List<Integer> expected = Arrays.asList(1, 0, 1);

        //when&then
        assertRandomNumberInRangeTest(
                    () -> {
                        roundService.moveCarsByRandom(actual);
                        List<Integer> moveAfter = actual.stream().map(Car::getPosition).collect(Collectors.toList());
                        assertThat(moveAfter).isEqualTo(expected);
                    },
                    MOVING_FORWARD, STOP, MOVING_FORWARD
        );
    }
}