package racingcar.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Stadium;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class CarRacingServiceTest {
    private final Stadium stadium = Stadium.getInstance();
    private final List<String> CARS = Arrays.asList("pobi","woni","jun");
    private final int TRYCOUNT = 5;
    private final String WINNER = "woni";
    private final CarRacingService carRacingService = new CarRacingService();

    @BeforeEach
    void setUp() {
        stadium.getCars().clear();
        stadium.setTryCount(0);
        carRacingService.init(CARS, TRYCOUNT);
    }

    @Test
    @DisplayName("경기 시작 전 자동차, 경기장 데이터를 초기화 한다")
    void initRacing(){
        // then
        assertEquals(3, stadium.getCars().size());
        assertEquals(TRYCOUNT, stadium.getTryCount());
    }

    @Test
    @DisplayName("시도할 횟수 만큼 자동차를 전진 또는 멈춘다")
    void startRacing(){
        // given
        List<Car> cars = stadium.getCars();

        // when
        carRacingService.start();

        // then
        for (Car car : cars) {
            assertEquals(TRYCOUNT, car.getRecordSize());
        }
    }

    @Test
    @DisplayName("경기 종료 후 우승자를 정하여 반환한다")
    void extractWinner(){
        // given
        List<Car> cars = stadium.getCars();
        for (Car car : cars) {
            if (car.getCarName().equals(WINNER)) {
                car.setStatus(9);
                car.run();
            }
        }
        carRacingService.start();

        // when
        List<String> winners = carRacingService.getWinners();

        // then
        assertThat(winners).contains(WINNER);
    }
}