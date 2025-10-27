package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.model.strategy.MovingRule;
import racingcar.model.vo.Name;
import racingcar.model.vo.Position;

class CarsTest {
    @Test
    void 자동차_일급_컬렉션_생성() {
        // given
        List<Car> carList = List.of(
                Car.of(new Name("pobi")),
                Car.of(new Name("woni"))
        );

        // when
        Cars cars = Cars.of(carList);

        // then
        assertThat(cars.getCars()).hasSize(2);
    }

    @Test
    void 자동차가_2대_미만이면_예외_발생() {
        // given
        List<Car> carList = createCars(1);

        // expected
        assertThatThrownBy(() -> Cars.of(carList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("경주를 하기 위해서는 자동차가 최소 2대 이상 있어야해요.");
    }

    @Test
    void 자동차가_10대를_초과하면_예외_발생() {
        // given
        List<Car> carList = createCars(11);

        // expected
        assertThatThrownBy(() -> Cars.of(carList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차는 최대 10대까지 생성할 수 있어요.");
    }

    @Test
    void 자동차_경계_값인_2대_생성_성공() {
        // given
        List<Car> carList = createCars(2);

        // when
        Cars cars = Cars.of(carList);

        // then
        assertThat(cars.getCars()).hasSize(2);
    }

    @Test
    void 자동차_경계_값인_10대_생성_성공() {
        // given
        List<Car> carList = createCars(10);

        // when
        Cars cars = Cars.of(carList);

        // then
        assertThat(cars.getCars()).hasSize(10);
    }

    @Test
    void 같은_이름의_자동차가_있을_경우_예외처리() {
        // given
        List<Car> carList = List.of(
                Car.of(new Name("pobi")),
                Car.of(new Name("pobi"))
        );

        // expected
        assertThatThrownBy(() -> Cars.of(carList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 중복될 수 없어요.");
    }

    @Test
    void 모든_자동차_이동() {
        // given
        List<Car> carList = createCars(3);
        Cars cars = Cars.of(carList);

        // when
        cars.moveAll(() -> true);

        // then
        for (Car car : cars.getCars()) {
            assertThat(car.getPosition().value())
                    .isOne();
        }
    }

    @Test
    void 위치_값이_가장_큰_자동차_찾기() {
        // given
        Car car1 = createMovedCar("pobi", 1);
        Car car2 = createMovedCar("woni", 0);
        Car car3 = createMovedCar("jun", 0);
        List<Car> carList = List.of(car1, car2, car3);

        Cars cars = Cars.of(carList);

        // when
        Position maxPosition = cars.getMaxPosition();

        // then
        assertThat(maxPosition.value()).isOne();
    }

    @Test
    void 위치_값이_동일한_경우_가장_큰_자동차_찾기() {
        // given
        Car car1 = createMovedCar("pobi", 1);
        Car car2 = createMovedCar("woni", 1);
        Car car3 = createMovedCar("jun", 1);
        List<Car> carList = List.of(car1, car2, car3);

        Cars cars = Cars.of(carList);

        // when
        Position maxPosition = cars.getMaxPosition();

        // then
        assertThat(maxPosition.value()).isOne();
    }

    @Test
    void 특정_위치의_자동차_찾기() {
        // given
        Car car1 = createMovedCar("pobi", 1);
        Car car2 = createMovedCar("woni", 1);
        Car car3 = createMovedCar("jun", 0);
        List<Car> carList = List.of(car1, car2, car3);
        Cars cars = Cars.of(carList);

        // when
        List<Car> actual = cars.findAllByPosition(new Position(1));

        // then
        assertThat(actual).hasSize(2);
        assertThat(actual)
                .extracting(car -> car.getName().value())
                .containsExactlyInAnyOrder("pobi", "woni");
    }

    private List<Car> createCars(int count) {
        return java.util.stream.IntStream.range(0, count)
                .mapToObj(i -> Car.of(new Name("car" + i)))
                .toList();
    }

    private Car createMovedCar(String name, int moveCount) {
        Car car = Car.of(new Name(name));
        MovingRule alwaysMove = () -> true;
        for (int i = 0; i < moveCount; i++) {
            car.move(alwaysMove);
        }
        return car;
    }
}
