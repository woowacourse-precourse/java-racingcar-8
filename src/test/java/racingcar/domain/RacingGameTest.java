package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class RacingGameTest {

    private final MovementStrategy ALWAYS_MOVE = () -> true;
    private final MovementStrategy NEVER_MOVE = () -> false;

    @Test
    void 시도_횟수가_1_이상이면_RacingGame이_정상적으로_생성되어야_한다() {
        Car pobi = new Car("pobi", ALWAYS_MOVE);
        Car woni = new Car("woni", NEVER_MOVE);
        Cars testCars = new Cars(List.of(pobi, woni));
        assertThat(new RacingGame(testCars, 5)).isNotNull();
    }

    @Test
    void playRound_호출_시_currentRound가_증가하고_자동차가_이동해야_한다() {
        Car pobi = new Car("pobi", ALWAYS_MOVE);
        Car woni = new Car("woni", NEVER_MOVE);
        Cars testCars = new Cars(List.of(pobi, woni));
        RacingGame game = new RacingGame(testCars, 3);
        game.playRound();
        assertThat(game.getCurrentRound()).isEqualTo(1);
        assertThat(pobi.getPosition()).isEqualTo(1);
        assertThat(woni.getPosition()).isEqualTo(0);
    }

    @Test
    void 총_라운드_수만큼_진행되면_isGameFinished는_true를_반환해야_한다() {
        Car pobi = new Car("pobi", ALWAYS_MOVE);
        Car woni = new Car("woni", NEVER_MOVE);
        Cars testCars = new Cars(List.of(pobi, woni));
        RacingGame game = new RacingGame(testCars, 2);
        game.playRound();
        game.playRound();
        assertThat(game.isGameFinished()).isTrue();
        game.playRound();
        assertThat(game.getCurrentRound()).isEqualTo(2);
    }

    @Test
    void 게임_종료_후_getWinners는_Cars의_우승자_목록을_반환해야_한다() {
        Car pobi = new Car("pobi", ALWAYS_MOVE);
        Car woni = new Car("woni", NEVER_MOVE);
        Cars testCars = new Cars(List.of(pobi, woni));
        RacingGame game = new RacingGame(testCars, 1);
        game.playRound();
        List<Car> winners = game.getWinners();
        assertThat(winners).containsExactly(pobi);
        assertThat(winners).doesNotContain(woni);
    }
}
