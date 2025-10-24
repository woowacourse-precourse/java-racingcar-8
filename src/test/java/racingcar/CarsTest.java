package racingcar;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarsTest {

    @Test
    void 중복된_이름이_있을_때_예외_발생() {
        List<String> duplicateNames = Arrays.asList("pobi", "woni", "pobi");
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);

        assertThatThrownBy(() -> new Cars(duplicateNames, moveStrategy))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    void 모든_자동차_이동() {
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Cars cars = new Cars(carNames, moveStrategy);

        cars.moveAll();

        List<Car> carList = cars.getCars();
        assertThat(carList).hasSize(3);
        assertThat(carList.get(0).getPosition()).isEqualTo(1);
        assertThat(carList.get(1).getPosition()).isEqualTo(1);
        assertThat(carList.get(2).getPosition()).isEqualTo(1);
    }

    @Test
    void 우승자_찾기_단독_우승() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car1 = new Car("pobi", moveStrategy);
        car1 = car1.move().move().move(); // 3번 이동

        Car car2 = new Car("woni", moveStrategy);
        car2 = car2.move().move(); // 2번 이동

        Car car3 = new Car("jun", moveStrategy);
        car3 = car3.move(); // 1번 이동

        Cars cars = new Cars(List.of(car1, car2, car3));
        RacingResult racingResult = new RacingResult();
        List<String> winners = racingResult.findWinners(cars);

        assertThat(winners).hasSize(1);
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    void 우승자_찾기_공동_우승() {
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Cars cars = new Cars(carNames, moveStrategy);

        cars.moveAll();
        cars.moveAll();

        List<String> winners = cars.findWinners();
        assertThat(winners).hasSize(3);
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @Test
    void 자동차_생성_성공() {
        List<String> carNames = Arrays.asList("pobi", "woni");
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Cars cars = new Cars(carNames, moveStrategy);

        List<Car> carList = cars.getCars();
        assertThat(carList).hasSize(2);
        assertThat(carList.get(0).getName()).isEqualTo("pobi");
        assertThat(carList.get(1).getName()).isEqualTo("woni");
    }
}
