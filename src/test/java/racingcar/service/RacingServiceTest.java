package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;
import java.util.Arrays;
import racingcar.domain.RacingGame;
import racingcar.domain.Car;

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

    @Test
    @DisplayName("우승자를 판정한다.")
    void getWinners_우승자판정() {
        RacingService racingService = new RacingService();
        RacingGame racingGame = new RacingGame(Arrays.asList("pobi", "woni", "jun"), 5);
        
        racingGame.getCars().get(0).move();
        racingGame.getCars().get(1).move();
        racingGame.getCars().get(1).move();
        
        List<Car> winners = racingService.getWinners(racingGame);
        
        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).getName()).isEqualTo("woni");
    }
}   
