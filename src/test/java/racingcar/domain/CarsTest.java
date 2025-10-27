package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.strategy.PowerGenerator;

import java.util.Arrays;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {

    @Test
    @DisplayName("moveAll은 모든 차를 조건에 맞게 움직인다")
    void moveAll() {

        Cars cars = new Cars(Arrays.asList("pobi", "woni", "jun"));

        PowerGenerator fakeGenerator = new PowerGenerator() {
            private int index = 0;
            private final List<Integer> numbers = Arrays.asList(4, 3, 5);

            @Override
            public int generate() {
                return numbers.get(index++);
            }
        };

        cars.moveAll(fakeGenerator);

        List<Car> carList = cars.getCarList();
        assertThat(carList.get(0).getPosition()).isEqualTo(1);
        assertThat(carList.get(1).getPosition()).isEqualTo(0);
        assertThat(carList.get(2).getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("findWinners는 가장 많이 전진한 우승자를 반환한다 (단독 우승)")
    void findWinner_single() {
        Cars cars = new Cars(Arrays.asList("pobi", "woni"));

        cars.getCarList().get(0).move(4);
        cars.getCarList().get(0).move(4);
        cars.getCarList().get(1).move(4);

        List<String> winners = cars.findWinners();

        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("findWinners는 가장 많이 전진한 우승자를 반환한다 (공동 우승)")
    void findWinners_multiple() {
        Cars cars = new Cars(Arrays.asList("pobi", "woni", "jun"));

        cars.getCarList().get(0).move(4);
        cars.getCarList().get(0).move(4);
        cars.getCarList().get(1).move(4);
        cars.getCarList().get(2).move(4);
        cars.getCarList().get(2).move(4);

        List<String> winners = cars.findWinners();

        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
    }
}
