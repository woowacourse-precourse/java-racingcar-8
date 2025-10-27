package racingcar.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.Car;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

class RaceRoundTest {

    private RaceRound raceRound;
    private List<Car> cars;

    @BeforeEach
    void setUp() {
        raceRound = new RaceRound();
        cars = Arrays.asList(
            new Car("pobi"),
            new Car("woni"),
            new Car("jun")
        );
    }

    @Test
    @DisplayName("1대의 자동차 경주 실행")
    void execute_SingleCar() {
        // given
        List<Car> singleCar = Arrays.asList(new Car("pobi"));
        
        // when
        raceRound.execute(singleCar);
        
        // then
        assertThat(singleCar.get(0).getPosition()).isGreaterThanOrEqualTo(0);
    }

    @Test
    @DisplayName("여러 대의 자동차 동시 경주")
    void execute_MultipleCars() {
        // given
        int initialPosition1 = cars.get(0).getPosition();
        int initialPosition2 = cars.get(1).getPosition();
        int initialPosition3 = cars.get(2).getPosition();
        
        // when
        raceRound.execute(cars);
        
        // then
        assertThat(cars.get(0).getPosition()).isGreaterThanOrEqualTo(initialPosition1);
        assertThat(cars.get(1).getPosition()).isGreaterThanOrEqualTo(initialPosition2);
        assertThat(cars.get(2).getPosition()).isGreaterThanOrEqualTo(initialPosition3);
    }

    @Test
    @DisplayName("라운드 완료: 모든 자동차의 위치 업데이트 확인")
    void execute_AllCarsPositionUpdated() {
        // given
        List<Integer> initialPositions = cars.stream()
            .map(Car::getPosition)
            .toList();
        
        // when
        raceRound.execute(cars);
        
        // then
        for (int i = 0; i < cars.size(); i++) {
            assertThat(cars.get(i).getPosition()).isGreaterThanOrEqualTo(initialPositions.get(i));
        }
    }

    @Test
    @DisplayName("빈 자동차 리스트로 경주 실행")
    void execute_EmptyCarList() {
        // given
        List<Car> emptyCars = Arrays.asList();
        
        // when & then
        assertThatCode(() -> raceRound.execute(emptyCars))
            .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("자동차 이름이 유지되는지 확인")
    void execute_CarNamesPreserved() {
        // given
        List<String> originalNames = cars.stream()
            .map(Car::getName)
            .toList();
        
        // when
        raceRound.execute(cars);
        
        // then
        for (int i = 0; i < cars.size(); i++) {
            assertThat(cars.get(i).getName()).isEqualTo(originalNames.get(i));
        }
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 5, 10})
    @DisplayName("여러 번의 라운드 실행")
    void execute_MultipleRounds(int roundCount) {
        // given
        List<Car> testCars = Arrays.asList(
            new Car("car1"),
            new Car("car2")
        );
        
        // when
        for (int i = 0; i < roundCount; i++) {
            raceRound.execute(testCars);
        }
        
        // then
        assertThat(testCars.get(0).getPosition()).isGreaterThanOrEqualTo(0);
        assertThat(testCars.get(1).getPosition()).isGreaterThanOrEqualTo(0);
    }
}
