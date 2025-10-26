package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CarsTest {

    @Test
    @DisplayName("쉼표로 구분된 이름으로 자동차 목록 생성")
    void createCarsWithNames() {
        Cars cars = new Cars("pobi,woni,jun");

        assertThat(cars.getCars()).hasSize(3);
    }

    @Test
    @DisplayName("중복된 이름이 있으면 예외 발생")
    void createCarsWithDuplicateNames() {
        assertThatThrownBy(() -> new Cars("pobi,woni,pobi"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("모든 자동차가 이동")
    void moveAllCars() {
        Cars cars = new Cars("pobi,woni");
        MoveStrategy alwaysMove = () -> true;

        cars.moveAll(alwaysMove);

        assertThat(cars.getCars())
                .allMatch(car -> car.getPosition() == 1);
    }

    @Test
    @DisplayName("가장 많이 이동한 자동차를 우승자로 반환")
    void findWinner() {
        Cars cars = new Cars("pobi,woni,jun");

        cars.getCars().get(0).move(() -> true);
        cars.getCars().get(0).move(() -> true);
        cars.getCars().get(0).move(() -> true);
        cars.getCars().get(1).move(() -> true);

        List<Car> winners = cars.getWinners();

        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("우승자가 여러 명일 경우 모두 반환")
    void findMultipleWinners() {
        Cars cars = new Cars("pobi,woni,jun");

        cars.getCars().get(0).move(() -> true);
        cars.getCars().get(0).move(() -> true);
        cars.getCars().get(1).move(() -> true);
        cars.getCars().get(1).move(() -> true);
        cars.getCars().get(2).move(() -> true);

        List<Car> winners = cars.getWinners();

        assertThat(winners).hasSize(2);
        assertThat(winners)
                .extracting(Car::getName)
                .containsExactlyInAnyOrder("pobi", "woni");
    }
}
