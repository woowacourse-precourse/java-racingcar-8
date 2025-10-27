package racingcar.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.repository.CarRepository;

public class RacingServiceTest {

    private RacingService racingService;
    private CarRepository carRepository;

    @BeforeEach
    void setUp() {
        carRepository = new CarRepository();
        racingService = new RacingService(carRepository);
    }

    @Test
    @DisplayName("차량 저장테스트")
    void saveCarsTest() {
        List<String> cars = List.of("pobi", "woni", "jun");
        racingService.saveCars(cars);

        assertThat(racingService.findCars())
                .extracting(Car::getName)
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("라운드 진행 테스트")
    void raceRoundTest() {
        List<String> cars = List.of("pobi", "woni", "jun");
        racingService.saveCars(cars);

        racingService.raceRound();

        assertThat(racingService.findCars())
                .allSatisfy(c ->
                        assertThat(c.getPosition()).isBetween(0, 1)
                );
    }

    @Test
    @DisplayName("최종우승자 조회 테스트")
    void findWinnersTest() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");
        car1.move();
        car2.move();
        car3.move();
        car1.move();
        car2.move();
        car2.move();
        car3.move();
        car1.move();

        carRepository.saveAll(List.of(car1, car2, car3));

        List<Car> winners = racingService.findWinners();
        assertThat(winners).extracting(Car::getName)
                .containsExactly("pobi", "woni");
    }

}
