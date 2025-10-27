package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarsTest {

    @Test
    void 자동차이름_목록으로_Cars_객체를_생성한다() {
        List<String> carNames = List.of("pobi", "woni", "jun");

        Cars cars = new Cars(carNames);

        assertThat(cars.getCars()).hasSize(3);
    }

    @Test
    void 자동차가_2대_미만이면_예외가_발생한다() {
        // given
        List<String> names = List.of("pobi");

        // when & then
        assertThatThrownBy(() -> new Cars(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("2대");
    }

    @Test
    void 특정_인덱스의_자동차를_전진시킨다() {
        // given
        List<String> names = List.of("pobi", "woni");
        Cars cars = new Cars(names);

        // when
        cars.moveForwardCar(0);

        // then
        List<Car> carList = cars.getCars();
        assertThat(carList.get(0).getPosition()).isEqualTo(1);
        assertThat(carList.get(1).getPosition()).isEqualTo(0);
    }

    @Test
    void 여러_자동차를_각각_전진시킬_수_있다() {
        // given
        List<String> names = List.of("pobi", "woni", "jun");
        Cars cars = new Cars(names);

        // when
        cars.moveForwardCar(0);
        cars.moveForwardCar(0);
        cars.moveForwardCar(1);
        cars.moveForwardCar(2);

        // then
        List<Car> carList = cars.getCars();
        assertThat(carList.get(0).getPosition()).isEqualTo(2);
        assertThat(carList.get(1).getPosition()).isEqualTo(1);
        assertThat(carList.get(2).getPosition()).isEqualTo(1);
    }

    @Test
    void 잘못된_인덱스로_전진시키면_예외가_발생한다() {
        // given
        List<String> names = List.of("pobi", "woni");
        Cars cars = new Cars(names);

        // when & then
        assertThatThrownBy(() -> cars.moveForwardCar(-1))
                .isInstanceOf(IndexOutOfBoundsException.class);

        assertThatThrownBy(() -> cars.moveForwardCar(2))
                .isInstanceOf(IndexOutOfBoundsException.class);
    }

    @Test
    void getCars로_자동차_목록을_반환한다() {
        // given
        List<String> names = List.of("pobi", "woni");
        Cars cars = new Cars(names);

        // when
        List<Car> carList = cars.getCars();

        // then
        assertThat(carList).hasSize(2);
        assertThat(carList.get(0).getName()).isEqualTo("pobi");
        assertThat(carList.get(1).getName()).isEqualTo("woni");
    }

    @Test
    void 단독_우승자를_찾는다() {
        // given
        List<String> names = List.of("pobi", "woni", "jun");
        Cars cars = new Cars(names);

        // pobi만 전진
        cars.moveForwardCar(0);
        cars.moveForwardCar(0);
        cars.moveForwardCar(0);

        // when
        List<Car> winners = cars.findWinners();

        // then
        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).getName()).isEqualTo("pobi");
        assertThat(winners.get(0).getPosition()).isEqualTo(3);
    }

    @Test
    void 공동_우승자를_찾는다() {
        // given
        List<String> names = List.of("pobi", "woni", "jun");
        Cars cars = new Cars(names);

        // pobi, jun만 전진 (같은 위치)
        cars.moveForwardCar(0);
        cars.moveForwardCar(0);
        cars.moveForwardCar(2);
        cars.moveForwardCar(2);

        // when
        List<Car> winners = cars.findWinners();

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).extracting(Car::getName)
                .containsExactlyInAnyOrder("pobi", "jun");
        assertThat(winners).allMatch(car -> car.getPosition() == 2);
    }

    @Test
    void 모든_자동차가_우승자일_수_있다() {
        // given
        List<String> names = List.of("pobi", "woni", "jun");
        Cars cars = new Cars(names);

        // 모두 같은 위치로 전진
        cars.moveForwardCar(0);
        cars.moveForwardCar(1);
        cars.moveForwardCar(2);

        // when
        List<Car> winners = cars.findWinners();

        // then
        assertThat(winners).hasSize(3);
        assertThat(winners).extracting(Car::getName)
                .containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @Test
    void 아무도_전진하지_않아도_우승자를_찾을_수_있다() {
        // given
        List<String> names = List.of("pobi", "woni");
        Cars cars = new Cars(names);

        // 아무도 전진 안 함 (모두 위치 0)

        // when
        List<Car> winners = cars.findWinners();

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).allMatch(car -> car.getPosition() == 0);
    }
}