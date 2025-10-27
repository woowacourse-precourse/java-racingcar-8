package racingcar.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.util.RandomNumberImpl;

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
        camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest(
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
        camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest(
                () -> {
                    boolean check = roundService.randomMoveSelect();
                    Assertions.assertThat(check).isEqualTo(false);
                },
                STOP
        );
    }
}