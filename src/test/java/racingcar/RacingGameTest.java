package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.NumberGenerator;
import racingcar.model.RacingGame;

public class RacingGameTest {

    // 무조건 전진하는 숫자 생성기
    class MoveGenerator implements NumberGenerator {

        @Override
        public int pick() {
            return 4;
        }
    }

    // 무조건 대기하는 숫자 생성기
    class StopGenerator implements NumberGenerator {

        @Override
        public int pick() {
            return 3;
        }
    }

    @Test
    void 경주에_참여하는_차들을_관리한다() {
        Car jun = new Car("jun");
        Car pobi = new Car("pobi");

        RacingGame racingGame = new RacingGame(List.of(jun, pobi), new StopGenerator());
        assertThat(racingGame.getCars()).hasSize(2);
        assertThat(racingGame.getCars()).contains(jun, pobi);
    }

    @Test
    void 각_차들에게_0에서_3사이의_무작위_값을_주입하면_차들은_대기한다() {
        Car jun = new Car("jun");
        Car pobi = new Car("pobi");
        NumberGenerator generator = new StopGenerator();

        RacingGame racingGame = new RacingGame(List.of(jun, pobi), generator);
        racingGame.playOneRound();

        assertThat(racingGame.getCars().get(0).getPosition()).isEqualTo(0);
        assertThat(racingGame.getCars().get(1).getPosition()).isEqualTo(0);
    }

    @Test
    void 각_차들에게_4에서_9사이의_무작위_값을_주입하면_차들은_전진한다() {
        Car jun = new Car("jun");
        Car pobi = new Car("pobi");
        NumberGenerator generator = new MoveGenerator();

        RacingGame racingGame = new RacingGame(List.of(jun, pobi), generator);
        racingGame.playOneRound();

        assertThat(racingGame.getCars().get(0).getPosition()).isEqualTo(1);
        assertThat(racingGame.getCars().get(1).getPosition()).isEqualTo(1);
    }

    @Test
    void 경주가_종료되면_가장_멀리_전진한_자동차를_반환한다() {
        Car jun = new Car("jun");
        Car pobi = new Car("pobi");
        NumberGenerator generator = new MoveGenerator();

        RacingGame racingGame = new RacingGame(List.of(jun, pobi), generator);
        jun.move(4);
        pobi.move(2);

        List<Car> winners = racingGame.getWinners();
        assertThat(winners).contains(jun);
        assertThat(winners).hasSize(1);
    }

    @Test
    void 경주가_종료되면_가장_멀리_전진한_자동차들을_반환한다() {
        Car jun = new Car("jun");
        Car pobi = new Car("pobi");
        NumberGenerator generator = new MoveGenerator();

        RacingGame racingGame = new RacingGame(List.of(jun, pobi), generator);
        racingGame.playOneRound();

        assertThat(racingGame.getWinners()).contains(jun, pobi);
    }
}
