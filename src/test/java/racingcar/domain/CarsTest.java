package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.strategy.RandomMoveStrategy;

class CarsTest {
    @Test
    void 자동차_목록_객체_생성_확인() {
        List<Car> carList = List.of(new Car("pobi"), new Car("woni"), new Car("jun"));
        Cars cars = new Cars(carList);
        assertThat(cars.getCars().size()).isEqualTo(3);
    }

    @Test
    void 자동차들_전진_확인() {
        RandomMoveStrategy randomMoveStrategy = new RandomMoveStrategy();
        List<Car> carList = List.of(new Car("pobi"), new Car("woni"), new Car("jun"));
        Cars cars = new Cars(carList);

        for (int i = 0; i < 1000; i++) {
            cars.moveAll(randomMoveStrategy);
        }

        assertThat(cars.getCars().stream().anyMatch(car -> car.getPosition() > 0)).isTrue();
    }

    @Test
    void 자동차들의_이름은_중복될_수_없다() {
        List<Car> carList = List.of(new Car("pobi"), new Car("pobi"), new Car("jun"));
        assertThatThrownBy(() -> new Cars(carList))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
