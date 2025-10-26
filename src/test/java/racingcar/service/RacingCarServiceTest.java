package racingcar.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Player;

public class RacingCarServiceTest {

    @Test
    @DisplayName("우승자를 찾는다")
    void getWinners() {
        List<String> carNames = Arrays.asList("seok", "hyun", "park");
        RacingCarService service = new RacingCarService(carNames);

        for (int i = 0; i < 10; i++) {
            service.playRound();
        }
        List<String> winners = service.getWinners();
        assertThat(winners).isNotEmpty();
    }

    @Test
    @DisplayName("라운드 진행 시 플레이어 목록을 반환한다")
    void playRound() {
        List<String> carNames = Arrays.asList("seok", "hyun", "park");
        RacingCarService service = new RacingCarService(carNames);

        List<Player> players = service.playRound();
        assertThat(players).hasSize(3);
    }
}
