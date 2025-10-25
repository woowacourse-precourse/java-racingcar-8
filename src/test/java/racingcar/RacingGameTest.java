package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class RacingGameTest {

    @Test
    void 라운드_진행과_우승자_계산_동작합니다() {
        // given
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"), new Car("jun"));
        // 패턴: [5,3,5] 반복 → pobi 이동, woni 정지, jun 이동
        NumberGenerator gen = new FakeNumberGenerator(5, 3, 5);
        RacingGame game = new RacingGame(cars, gen, new DefaultMoveRule());

        // when
        game.run(5, list -> {}); // 5라운드 진행

        // then
        assertThat(cars.get(0).getPosition()).isEqualTo(5);
        assertThat(cars.get(1).getPosition()).isEqualTo(0);
        assertThat(cars.get(2).getPosition()).isEqualTo(5);
        assertThat(game.getWinnerNames()).containsExactly("pobi", "jun");
    }

    @Test
    void 이동규칙_경계값_검증합니다() {
        DefaultMoveRule rule = new DefaultMoveRule();
        assertThat(rule.canMove(3)).isFalse();
        assertThat(rule.canMove(4)).isTrue();
    }
}

