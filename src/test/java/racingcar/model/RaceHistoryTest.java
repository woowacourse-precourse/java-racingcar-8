package racingcar.model;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class RaceHistoryTest {

    @Test
    @DisplayName("RaceHistory에 상태 추가 후 확인")
    void addHistory() {
        RaceHistory raceHistory = new RaceHistory();

        Car car1 = new Car("young", 1);
        Car car2 = new Car("pobi", 2);
        List<Car> cars = List.of(car1, car2);
        Cars currentState = Cars.fromCars(cars);

        raceHistory.add(currentState);

        List<Cars> currentRaceHistory = raceHistory.getRaceHistory();
        assertThat(currentRaceHistory).hasSize(1);

        List<Car> record = currentRaceHistory.get(0).getCars();
        assertThat(record).hasSize(2);

        assertThat(record.get(0).getName()).isEqualTo("young");
        assertThat(record.get(0).getPosition()).isEqualTo(1);
        assertThat(record.get(1).getName()).isEqualTo("pobi");
        assertThat(record.get(1).getPosition()).isEqualTo(2);

        car1.move();
        assertThat(record.get(0).getPosition()).isEqualTo(1);
    }
}
