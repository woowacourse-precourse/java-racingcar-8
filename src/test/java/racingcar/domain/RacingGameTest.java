package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Arrays;
import static org.assertj.core.api.Assertions.assertThat;


@DisplayName("RacingGame 테스트")
public class RacingGameTest {

    @Test
    @DisplayName("RacingGame 생성 시 자동차 이름 리스트와 시도 횟수를 받아서 RacingGame 객체를 생성한다.")
    void createRacingGame_생성() {
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        int attempts = 5;
        
        RacingGame racingGame = new RacingGame(carNames, attempts);
        
        assertThat(racingGame.getCars()).hasSize(3);
        assertThat(racingGame.getAttempts()).isEqualTo(5);
        assertThat(racingGame.getCars().get(0).getName()).isEqualTo("pobi");
        assertThat(racingGame.getCars().get(1).getName()).isEqualTo("woni");
        assertThat(racingGame.getCars().get(2).getName()).isEqualTo("jun");
    }

    @Test
    @DisplayName("RacingGame 생성사 자동차 초기 위치는 0 이다.")
    void createRacingGame_초기위치0() {
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        RacingGame racingGame = new RacingGame(carNames, 1);
        
        List<Car> cars = racingGame.getCars();
        
        assertThat(cars.get(0).getPosition()).isEqualTo(0);
        assertThat(cars.get(1).getPosition()).isEqualTo(0);
        assertThat(cars.get(2).getPosition()).isEqualTo(0);
    }

}
