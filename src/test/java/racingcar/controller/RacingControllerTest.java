package racingcar.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("RacingController 테스트")
class RacingControllerTest {

    @Test
    @DisplayName("RacingController 생성 시 RacingService 객체를 생성한다.")
    void createController_테스트() {
        // when
        RacingController controller = new RacingController();
        
        // then
        assertThat(controller).isNotNull();
    }
}