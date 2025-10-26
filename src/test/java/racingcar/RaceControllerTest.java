package racingcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.ArrayList;
import java.util.List;

public class RaceControllerTest {

    private RaceController raceController;

    @BeforeEach
    void setUp() {
        String[] carNames = {"pobi", "woni", "jun"};
        raceController = new RaceController(carNames);
    }

    @Test
    @DisplayName("RaceController가 자동차 리스트를 올바르게 초기화한다")
    void initializeCarList_whenRaceControllerCreated() {
        assertThat(raceController).isNotNull();
    }

    @Test
    @DisplayName("여러 번 이동 시 최대 위치를 가진 우승자가 존재한다")
    void findWinner_whenCarsMoveMultipleTimes() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");

        pobi.move(8);
        pobi.move(9);
        woni.move(3);
        jun.move(7);
        jun.move(4);

        List<Car> cars = new ArrayList<>();
        cars.add(pobi);
        cars.add(woni);
        cars.add(jun);

        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }

        assertThat(maxPosition).isEqualTo(2);
    }

    @Test
    @DisplayName("동일한 위치의 공동 우승자가 존재할 수 있다")
    void detectMultipleWinners_whenPositionsAreEqual() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");

        pobi.move(8);
        jun.move(9);

        assertThat(pobi.getPosition()).isEqualTo(jun.getPosition());
    }
}
