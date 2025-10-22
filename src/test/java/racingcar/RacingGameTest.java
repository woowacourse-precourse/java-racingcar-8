package racingcar;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

class RacingGameTest {
    
    @Test
    void 자동차_목록으로_게임_생성() {
        List<String> carNames = List.of("pobi", "woni", "jun");
        RacingGame game = new RacingGame(carNames);
        
        assertThat(game.getCars()).hasSize(3);
        assertThat(game.getCars().get(0).getName()).isEqualTo("pobi");
        assertThat(game.getCars().get(1).getName()).isEqualTo("woni");
        assertThat(game.getCars().get(2).getName()).isEqualTo("jun");
    }
    
    @Test
    void 한_라운드_진행() {
        List<String> carNames = List.of("pobi", "woni");
        RacingGame game = new RacingGame(carNames);
        
        game.playRound();
        
        // 랜덤 값에 따라 이동 여부가 결정되므로 위치가 0 또는 1인지 확인
        for (Car car : game.getCars()) {
            assertThat(car.getPosition()).isBetween(0, 1);
        }
    }
    
    @Test
    void 우승자_찾기() {
        List<String> carNames = List.of("pobi", "woni");
        RacingGame game = new RacingGame(carNames);
        
        // 여러 라운드 진행
        game.playGame(5);
        
        List<String> winners = game.findWinners();
        assertThat(winners).isNotEmpty();
        assertThat(winners).allMatch(name -> name.equals("pobi") || name.equals("woni"));
    }
}