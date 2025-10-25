package racingcar.model;


import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarsTest {
    private Cars cars;

    @BeforeEach
    void setUp() {
        List<Car> carList = List.of(new Car.Builder().name("하하").build(), new Car.Builder().name("호호").build(),
                new Car.Builder().name("히히").build());
        cars = new Cars.Builder().build(carList);
    }

    @Test
    @DisplayName("gamePlay를 실행하면 자동차들이 이동 시도한다")
    void gamePlay_movesCars() {
        int plays = 3;

        cars.gamePlay(plays);

        int movedCars = (int) cars.getWinners().stream().filter(car -> car.getScore() > 0).count();

        assertThat(movedCars).isBetween(0, 3);
    }

    @Test
    @DisplayName("getWinners는 최고 점수를 가진 자동차만 반환한다")
    void getWinners_returnsHighestScoreCars() {
        Car car1 = new Car.Builder().name("하하").build();
        Car car2 = new Car.Builder().name("호호").build();
        Car car3 = new Car.Builder().name("히히").build();

        for (int i = 0; i < 3; i++) {
            car1.move();
            car3.move();
        }
        car2.move();

        List<Car> carsList = List.of(car1, car2, car3);
        Cars cars = new Cars.Builder().build(carsList);

        List<Car> winners = cars.getWinners();

        assertThat(winners).extracting(Car::getName).containsExactlyInAnyOrder("하하", "히히");
    }

    @Test
    @DisplayName("playCount가 유효하지 않으면 gamePlay는 실행되지 않는다")
    void gamePlay_invalidCount_throwsException() {
        int invalidPlays = 600; // 500 초과

        assertThatThrownBy(() -> cars.gamePlay(invalidPlays)).isInstanceOf(IllegalArgumentException.class);
    }
}