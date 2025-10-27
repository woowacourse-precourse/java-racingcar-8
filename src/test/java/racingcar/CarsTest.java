package racingcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.strategy.FixedMovementStrategy;
import java.util.Arrays;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Cars class")
class CarsTest {
    private static final String CAR_NAME_1 = "pobi";
    private static final String CAR_NAME_2 = "woni";

    private FixedMovementStrategy alwaysMoveStrategy;
    private FixedMovementStrategy neverMoveStrategy;

    @BeforeEach
    void setUp() {
        alwaysMoveStrategy = new FixedMovementStrategy(true);
        neverMoveStrategy = new FixedMovementStrategy(false);
    }

    @Nested
    @DisplayName("Constructor tests")
    class ConstructorTest {

        @Test
        @DisplayName("Creates Cars from list of car names")
        void createCars_fromNameList() {
            List<String> carNames = Arrays.asList(CAR_NAME_1, CAR_NAME_2);
            Cars cars = new Cars(carNames, alwaysMoveStrategy);

            List<Car> actualCars = cars.getCars();
            assertThat(actualCars).hasSize(2);
            assertThat(actualCars.get(0).getName()).isEqualTo(CAR_NAME_1);
            assertThat(actualCars.get(1).getName()).isEqualTo(CAR_NAME_2);
        }

        @Test
        @DisplayName("Throws exception for null car names")
        void createCars_shouldThrowException_whenCarNamesIsNull() {
            assertThatThrownBy(() -> new Cars(null, alwaysMoveStrategy))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Car names cannot be null");
        }
    }

    @Nested
    @DisplayName("moveAll method tests")
    class MoveAllMethodTest {

        @Test
        @DisplayName("All cars move when strategy returns true")
        void moveAll_shouldMoveAllCars_whenStrategyReturnsTrue() {
            List<String> carNames = Arrays.asList(CAR_NAME_1, CAR_NAME_2);
            Cars cars = new Cars(carNames, alwaysMoveStrategy);

            cars.moveAll();

            List<Car> actualCars = cars.getCars();
            assertThat(actualCars).allMatch(car -> car.getPosition() == 1);
        }

        @Test
        @DisplayName("No cars move when strategy returns false")
        void moveAll_shouldNotMoveAnyCar_whenStrategyReturnsFalse() {
            List<String> carNames = Arrays.asList(CAR_NAME_1, CAR_NAME_2);
            Cars cars = new Cars(carNames, neverMoveStrategy);

            cars.moveAll();

            List<Car> actualCars = cars.getCars();
            assertThat(actualCars).allMatch(car -> car.getPosition() == 0);
        }
    }

    @Nested
    @DisplayName("findMaxPosition method tests")
    class FindMaxPositionMethodTest {

        @Test
        @DisplayName("Returns 0 when no cars have moved")
        void findMaxPosition_shouldReturnZero_whenNoCarsHaveMoved() {
            List<String> carNames = Arrays.asList(CAR_NAME_1, CAR_NAME_2);
            Cars cars = new Cars(carNames, neverMoveStrategy);

            int maxPosition = cars.findMaxPosition();

            assertThat(maxPosition).isEqualTo(0);
        }

        @Test
        @DisplayName("Returns 1 when cars have moved once")
        void findMaxPosition_shouldReturnOne_whenCarsHaveMovedOnce() {
            List<String> carNames = Arrays.asList(CAR_NAME_1, CAR_NAME_2);
            Cars cars = new Cars(carNames, alwaysMoveStrategy);
            cars.moveAll();

            int maxPosition = cars.findMaxPosition();

            assertThat(maxPosition).isEqualTo(1);
        }
    }

    @Nested
    @DisplayName("findWinners method tests")
    class FindWinnersMethodTest {

        @Test
        @DisplayName("Returns all cars when all have same position")
        void findWinners_shouldReturnAllCars_whenAllHaveSamePosition() {
            List<String> carNames = Arrays.asList(CAR_NAME_1, CAR_NAME_2);
            Cars cars = new Cars(carNames, neverMoveStrategy);

            List<String> winners = cars.findWinners();

            assertThat(winners).hasSize(2);
            assertThat(winners).containsExactlyInAnyOrder(CAR_NAME_1, CAR_NAME_2);
        }

        @Test
        @DisplayName("Returns both cars when both have same position")
        void findWinners_shouldReturnBothCars_whenBothHaveSamePosition() {
            List<String> carNames = Arrays.asList(CAR_NAME_1, CAR_NAME_2);
            Cars cars = new Cars(carNames, alwaysMoveStrategy);
            cars.moveAll();

            List<String> winners = cars.findWinners();

            assertThat(winners).hasSize(2);
            assertThat(winners).containsExactlyInAnyOrder(CAR_NAME_1, CAR_NAME_2);
        }
    }

    @Nested
    @DisplayName("getCars method tests")
    class GetCarsMethodTest {

        @Test
        @DisplayName("Returns defensive copy of cars list")
        void getCars_shouldReturnDefensiveCopy() {
            List<String> carNames = Arrays.asList(CAR_NAME_1, CAR_NAME_2);
            Cars cars = new Cars(carNames, alwaysMoveStrategy);

            List<Car> carsList = cars.getCars();
            int originalSize = carsList.size();

            assertThatThrownBy(() -> carsList.clear())
                .isInstanceOf(UnsupportedOperationException.class);

            List<Car> carsListAgain = cars.getCars();
            assertThat(carsListAgain).hasSize(originalSize);
        }
    }
}