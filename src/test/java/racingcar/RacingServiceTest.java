package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import racingcar.controller.RacingController;
import racingcar.controller.View;
import racingcar.service.RacingService;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

public class RacingServiceTest  extends NsTest {

    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 게임_기록_기능_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "3");
                    assertThat(output()).contains("pobi : -", "woni : ");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 최종_우승자_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("woni,pobi", "3");
                    assertThat(output()).contains("최종 우승자 : woni");
                },
                MOVING_FORWARD, STOP
        );
    }


    @Override
    public void runMain(){
        View view=new View();
        RacingService racingService=new RacingService();
        RacingController racingController = new RacingController(view,racingService);
        racingController.doRacingGame();
    }

}
