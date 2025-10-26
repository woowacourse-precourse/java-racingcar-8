package racingcar.controller;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class RacingGameControllerTest {
    @Test
    void controller_생성_테스트() {
        RacingGameController controller = new RacingGameController();
        assertThat(controller).isNotNull();
    }
}

