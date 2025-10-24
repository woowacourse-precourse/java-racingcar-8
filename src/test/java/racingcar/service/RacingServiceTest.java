package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;
import java.util.Arrays;
import racingcar.domain.RacingGame;

@DisplayName("RacingService 테스트")
public class RacingServiceTest {

    @Test
    @DisplayName("RacingService 생성 시 RacingGame 객체를 생성한다.")
    void createRacingGame_생성() {
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        int attempts = 5;
        
        RacingService racingService = new RacingService();
        RacingGame racingGame = racingService.createRacingGame(carNames, attempts);
        
        assertThat(racingGame.getCars()).hasSize(3);
        assertThat(racingGame.getAttempts()).isEqualTo(5);
    }
}   
