package racingcar.domain.race.judge;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.car.Car;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class DistanceBasedWinnerJudgeTest {

    private DistanceBasedWinnerJudge judge;

    @BeforeEach
    void setUp() {
        judge = new DistanceBasedWinnerJudge();
    }

    @DisplayName("Winner가 한명인 경우 해당 차를 반환한다.")
    @Test
    void should_FindSingleWinner() {
        // given
        Car car1 = Car.create("car1");
        Car car2 = Car.create("car2");
        Car car3 = Car.create("car3");
        
        car1 = car1.movePosition(5);
        car2 = car2.movePosition(3);
        car3 = car3.movePosition(2);
        
        List<Car> cars = Arrays.asList(car1, car2, car3);

        // when
        List<Car> winners = judge.findWinners(cars);

        // then
        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).carName().toString()).isEqualTo("car1");
    }

    @DisplayName("Winner가 여러명인 경우 해당 차들을 반환한다.")
    @Test
    void should_FindMultipleWinners() {
        // given
        Car car1 = Car.create("car1");
        Car car2 = Car.create("car2");
        Car car3 = Car.create("car3");
        
        car1 = car1.movePosition(5);
        car2 = car2.movePosition(5);
        car3 = car3.movePosition(2);
        
        List<Car> cars = Arrays.asList(car1, car2, car3);

        // when
        List<Car> winners = judge.findWinners(cars);

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).extracting(car -> car.carName().toString())
                .containsExactlyInAnyOrder("car1", "car2");
    }

    @DisplayName("모든 차가 같은 위치에 있을 때 모두 Winner로 반환한다")
    @Test
    void should_FindAllWinners_When_AllSamePosition() {
        // given
        Car car1 = Car.create("car1");
        Car car2 = Car.create("car2");
        Car car3 = Car.create("car3");
        
        car1 = car1.movePosition(3);
        car2 = car2.movePosition(3);
        car3 = car3.movePosition(3);
        
        List<Car> cars = Arrays.asList(car1, car2, car3);

        // when
        List<Car> winners = judge.findWinners(cars);

        // then
        assertThat(winners).hasSize(3);
        assertThat(winners).extracting(car -> car.carName().toString())
                .containsExactlyInAnyOrder("car1", "car2", "car3");
    }

    @DisplayName("모든 차가 시작점에 있을 때 모두 Winner로 반환한다")
    @Test
    void should_FindAllWinners_When_AllAtStartingPosition() {
        // given
        Car car1 = Car.create("car1");
        Car car2 = Car.create("car2");
        
        List<Car> cars = Arrays.asList(car1, car2);

        // when
        List<Car> winners = judge.findWinners(cars);

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).extracting(car -> car.carName().toString())
                .containsExactlyInAnyOrder("car1", "car2");
    }
}

