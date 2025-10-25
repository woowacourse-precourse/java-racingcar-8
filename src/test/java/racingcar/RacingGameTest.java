package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.FixedGenerator;
import racingcar.domain.Car;
import racingcar.domain.RacingGame;


class RacingGameTest {

    @Test
    void createCars_입력한_이름_리스트로_Car_객체들을_생성한다() {
        RacingGame game = new RacingGame();
        List<String> names = Arrays.asList("pobi", "woni", "jun");

        List<Car> cars = game.createCars(names, new FixedGenerator(4));

        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
    }

    @Test
    void runOneRound_모든_차가_한_번씩_이동_시도한다() {
        RacingGame game = new RacingGame();
        List<Car> cars = game.createCars(Arrays.asList("pobi", "woni"), new FixedGenerator(5));

        game.runOneRound(cars);

        assertThat(cars.get(0).getPosition()).isEqualTo(1);
        assertThat(cars.get(1).getPosition()).isEqualTo(1);
    }

    @Test
    void findWinners_가장_멀리_간_차를_찾는다() {
        RacingGame game = new RacingGame();
        Car pobi = new Car("pobi", new FixedGenerator(5));
        Car woni = new Car("woni", new FixedGenerator(5));

        pobi.moveIfPossible();
        pobi.moveIfPossible(); // pobi 2칸 이동
        woni.moveIfPossible(); // woni 1칸 이동

        List<String> winners = game.findWinners(Arrays.asList(pobi, woni));

        assertThat(winners).containsExactly("pobi");
    }

    @Test
    void findWinners_공동_우승자도_모두_반환한다() {
        RacingGame game = new RacingGame();
        Car pobi = new Car("pobi", new FixedGenerator(5));
        Car woni = new Car("woni", new FixedGenerator(5));

        pobi.moveIfPossible();
        woni.moveIfPossible();

        List<String> winners = game.findWinners(Arrays.asList(pobi, woni));

        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }

    @Test
    void runOneRound_이동불가한_경우_멈춰있다() {
        RacingGame game = new RacingGame();
        List<Car> cars = game.createCars(Arrays.asList("pobi"), new FixedGenerator(2)); // 2 → 이동 불가

        game.runOneRound(cars);

        assertThat(cars.get(0).getPosition()).isEqualTo(0);
    }
}
