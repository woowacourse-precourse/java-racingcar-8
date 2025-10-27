package racingcar.service.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Stadium;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WinnerPositionCalculatorTest {
    private final List<String> CARS = Arrays.asList("pobi","woni","jun");
    private final int WINNER_POSITION = 4;
    private final int TRY_COUNT = 4;

    @BeforeEach
    void setUp() {
        List<String> cars = CARS;
        int tryCount = TRY_COUNT;
        Stadium stadium = Stadium.getInstance();
        stadium.setTryCount(tryCount);

        for(String car : cars) {
            stadium.addCar(new Car(car));
        }

        for(int i = 0; i < tryCount; i++) {
            for(int j=0; j < stadium.getCars().size(); j++) {
                Car car = stadium.getCars().get(j);
                car.setStatus(tryCount+i-j);
                car.run();
            }
        }
    }

    @Test
    @DisplayName("우승자의 위치 4를 반환한다")
    void getWinnerPosition() {
        // given
        Stadium stadium = Stadium.getInstance();
        List<Car> cars = stadium.getCars();

        // when
        int winnerPosition = WinnerPositionCalculator.run(cars);

        // then
        assertEquals(WINNER_POSITION, winnerPosition);
    }

    @Test
    @DisplayName("우승자의 위치 4가 아니면 실패해야 한다")
    void getWinnerPosition_InvalidCase() {
        // given
        Stadium stadium = Stadium.getInstance();
        List<Car> cars = stadium.getCars();

        // when
        int winnerPosition = WinnerPositionCalculator.run(cars);

        // then
        assertNotEquals(WINNER_POSITION+1, winnerPosition);
    }
}