package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarsTest {

    @Test
    @DisplayName("모든 자동차가 함께 이동한다")
    void 전체_이동() {
        assertRandomNumberInRangeTest(() -> {
            List<Car> carList = List.of(new Car(CarName.from("sia")), new Car(CarName.from("korea")),
                    new Car(CarName.from("lion")));
            Cars cars = new Cars(carList);

            cars.moveAll();

            List<CarStatus> statuses = cars.getGameStatus();
            assertThat(statuses).hasSize(3);
        }, 4, 3, 4);
    }

    @Test
    @DisplayName("우승자를 찾는다")
    void 우승자_찾기() {
        assertRandomNumberInRangeTest(() -> {
            List<Car> carList = List.of(new Car(CarName.from("sia")), new Car(CarName.from("korea")));
            Cars cars = new Cars(carList);

            cars.moveAll();

            List<String> winners = cars.getWinnerNames();
            assertThat(winners).containsExactly("sia");
        }, 4, 3);
    }

    @Test
    @DisplayName("공동 우승자를 모두 찾는다")
    void 공동_우승자_찾기() {
        assertRandomNumberInRangeTest(() -> {
            List<Car> carList = List.of(new Car(CarName.from("sia")), new Car(CarName.from("korea")),
                    new Car(CarName.from("lion")));
            Cars cars = new Cars(carList);

            cars.moveAll();

            List<String> winners = cars.getWinnerNames();
            assertThat(winners).hasSize(2);
        }, 4, 4, 3);
    }

    @Test
    @DisplayName("게임 상태를 반환한다")
    void 게임_상태_반환() {
        assertRandomNumberInRangeTest(() -> {
            List<Car> carList = List.of(new Car(CarName.from("sia")), new Car(CarName.from("korea")));
            Cars cars = new Cars(carList);

            cars.moveAll();

            List<CarStatus> statuses = cars.getGameStatus();
            assertThat(statuses.get(0).getName()).isEqualTo("sia");
            assertThat(statuses.get(1).getName()).isEqualTo("korea");
        }, 4, 3);
    }
}