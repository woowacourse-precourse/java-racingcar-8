package racingcar.application;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.MoveStrategy;
import racingcar.domain.RacingGame;
import racingcar.domain.Winner;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingServiceTest {

    @Test
    @DisplayName("경주 게임 생성")
    void createRacingGame() {
        RacingService racingService = new RacingService(new TestMoveStrategy());
        List<String> carNames = List.of("pobi", "woni");
        int attemptCount = 3;
        
        RacingGame racingGame = racingService.createRacingGame(carNames, attemptCount);
        
        assertThat(racingGame.getAttemptCount()).isEqualTo(attemptCount);
        assertThat(racingGame.getCars()).hasSize(2);
    }

    @Test
    @DisplayName("경주 게임 실행")
    void playRacingGame() {
        // 각 자동차마다 다른 랜덤값을 받음: pobi(4,3), woni(3,4)
        RacingService racingService = new RacingService(new TestMoveStrategy(4, 3, 3, 4));
        RacingGame racingGame = racingService.createRacingGame(List.of("pobi", "woni"), 2);
        
        racingService.playRacingGame(racingGame);
        
        // pobi: 4(이동), 3(정지) = 1번 이동
        // woni: 3(정지), 4(이동) = 1번 이동
        assertThat(racingGame.getCars().get(0).getPosition().getValue()).isEqualTo(1);
        assertThat(racingGame.getCars().get(1).getPosition().getValue()).isEqualTo(1);
    }

    @Test
    @DisplayName("우승자 판별")
    void determineWinner() {
        RacingService racingService = new RacingService(new TestMoveStrategy(4, 3));
        RacingGame racingGame = racingService.createRacingGame(List.of("pobi", "woni"), 1);
        
        racingService.playRacingGame(racingGame);
        Winner winner = racingService.determineWinner(racingGame);
        
        assertThat(winner.getWinnerNames()).containsExactly("pobi");
    }

    @Test
    @DisplayName("현재 결과 조회")
    void getCurrentResults() {
        RacingService racingService = new RacingService(new TestMoveStrategy(4, 3));
        RacingGame racingGame = racingService.createRacingGame(List.of("pobi", "woni"), 1);
        
        racingService.playRacingGame(racingGame);
        List<String> results = racingService.getCurrentResults(racingGame);
        
        assertThat(results).hasSize(2);
        assertThat(results.get(0)).isEqualTo("pobi : -");
        assertThat(results.get(1)).isEqualTo("woni : ");
    }

    private static class TestMoveStrategy implements MoveStrategy {
        private final int[] values;
        private int index = 0;

        public TestMoveStrategy(int... values) {
            this.values = values;
        }

        @Override
        public int generateRandomValue() {
            return values[index++ % values.length];
        }
    }
}
