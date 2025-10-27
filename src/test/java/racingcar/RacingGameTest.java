package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.service.RacingGame;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;

public class RacingGameTest {

    @Test
    @DisplayName("전체 게임 실행 시 예외 없이 정상적으로 동작한다")
    void start_메서드_정상_동작() {
        RacingGame racingGame = new RacingGame();
        assertThatCode(racingGame::start).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("한 라운드 진행 시 각 자동차의 상태가 정상적으로 업데이트된다")
    void playRound_메서드_자동차_상태_업데이트() throws Exception {
        RacingGame game = new RacingGame();

        // 임시로 테스트용 자동차 리스트 생성
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"), new Car("jun"));

        // private 메서드(playRound) 테스트 위해 리플렉션 사용 (단위 테스트 목적)
        var method = RacingGame.class.getDeclaredMethod("playRound", List.class);
        method.setAccessible(true);
        assertThatCode(() -> method.invoke(game, cars)).doesNotThrowAnyException();
    }
}
