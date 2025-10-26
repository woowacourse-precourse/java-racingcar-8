package racingcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {
    private Cars cars;

    @BeforeEach
    void setUp() {
        cars = new Cars();
    }

    @Test
    @DisplayName("addCar: 이름 목록으로 Car 객체들을 올바르게 생성하는지 확인")
    void addCars() {
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");

        cars.addCar(carNames);

        List<Car> carList = cars.getCars();
        assertThat(carList).hasSize(3);

        assertThat(carList.get(0).getName()).isEqualTo("pobi");
        assertThat(carList.get(1).getName()).isEqualTo("woni");
        assertThat(carList.get(2).getName()).isEqualTo("jun");
        assertThat(carList.get(0).getStateCount()).isEqualTo(0);
    }

    @Test
    @DisplayName("Winner: 단독 우승자를 정확히 반환하는지 확인 (pobi=2, woni=3, jun=1)")
    void findSingleWinner() {
        cars.addCar(Arrays.asList("pobi", "woni", "jun"));

        List<Car> carList = cars.getCars();
        Car pobi = carList.get(0);
        Car woni = carList.get(1);
        Car jun = carList.get(2);

        pobi.move(5);
        pobi.move(5);

        woni.move(5);
        woni.move(5);
        woni.move(5);

        jun.move(5);
        jun.move(1);

        List<String> winners = cars.Winner();

        assertThat(winners).hasSize(1);
        assertThat(winners.get(0)).isEqualTo("woni");
    }

    @Test
    @DisplayName("Winner: 공동 우승자를 정확히 반환하는지 확인 (pobi=3, woni=1, jun=3)")
    void findJointWinners() {
        cars.addCar(Arrays.asList("pobi", "woni", "jun"));

        List<Car> carList = cars.getCars();
        Car pobi = carList.get(0);
        Car woni = carList.get(1);
        Car jun = carList.get(2);

        pobi.move(5);
        pobi.move(5);
        pobi.move(5);

        woni.move(5);
        woni.move(5);
        woni.move(0);

        jun.move(5);
        jun.move(5);
        jun.move(5);

        List<String> winners = cars.Winner();

        assertThat(winners).hasSize(2); // 우승자는 2명

        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
    }

}