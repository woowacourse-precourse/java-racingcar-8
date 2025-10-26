package racingcar.controller;

import org.junit.jupiter.api.Test;
import racingcar.service.RacingGameService;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameControllerTest {

    @Test
    void 컨트롤러가_입력값을_받아_게임을_실행하고_우승자를_반환한다() {
        RacingGameService service = new RacingGameService();
        RacingGameController controller = new RacingGameController(service);

        String inputNames = "pobi,woni";
        int roundCount = 2;

        String winners = controller.startGame(inputNames, roundCount);

        assertThat(winners).isNotEmpty();
    }
}
