package racingcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.strategy.FixedMovementStrategy;
import racingcar.strategy.RandomMovementStrategy;
import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Car class")
class CarTest {
    private static final String CAR_NAME = "pobi";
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
        @DisplayName("Car is created with initial position 0")
        void createCar_initialPositionIsZero() {
            Car car = new Car(CAR_NAME, neverMoveStrategy);

            assertThat(car.getName()).isEqualTo(CAR_NAME);
            assertThat(car.getPosition()).isEqualTo(0);
        }
    }

    @Nested
    @DisplayName("move method tests")
    class MoveMethodTest {

        @Test
        @DisplayName("Position increases by 1 when strategy returns true")
        void move_shouldIncreasePosition_whenStrategyReturnsTrue() {
            Car car = new Car(CAR_NAME, alwaysMoveStrategy);
            int initialPosition = car.getPosition();

            car.move();

            assertThat(car.getPosition()).isEqualTo(initialPosition + 1);
        }

        @Test
        @DisplayName("Position stays same when strategy returns false")
        void move_shouldNotChangePosition_whenStrategyReturnsFalse() {
            Car car = new Car(CAR_NAME, neverMoveStrategy);
            int initialPosition = car.getPosition();

            car.move();

            assertThat(car.getPosition()).isEqualTo(initialPosition);
        }

        @Test
        @DisplayName("Car moves forward when random number is 4 or more")
        void move_shouldIncreasePosition_whenRandomNumberIsFourOrMore() {
            Car car = new Car(CAR_NAME, new RandomMovementStrategy());

            assertRandomNumberInRangeTest(
                () -> {
                    car.move();
                    assertThat(car.getPosition()).isEqualTo(1);
                },
                4
            );
        }

        @Test
        @DisplayName("Car stays still when random number is 3 or less")
        void move_shouldNotChangePosition_whenRandomNumberIsThreeOrLess() {
            Car car = new Car(CAR_NAME, new RandomMovementStrategy());

            assertRandomNumberInRangeTest(
                () -> {
                    car.move();
                    assertThat(car.getPosition()).isEqualTo(0);
                },
                3
            );
        }
    }

    @Nested
    @DisplayName("isAtPosition method tests")
    class IsAtPositionTest {

        @Test
        @DisplayName("Returns true when car is at specified position")
        void isAtPosition_returnsTrue_whenCarIsAtSpecifiedPosition() {
            Car car = new Car(CAR_NAME, neverMoveStrategy);

            assertThat(car.isAtPosition(0)).isTrue();
            assertThat(car.isAtPosition(1)).isFalse();
        }

        @Test
        @DisplayName("Returns correct position after movement")
        void isAtPosition_returnsCorrectPosition_afterMovement() {
            Car car = new Car(CAR_NAME, alwaysMoveStrategy);
            car.move();

            assertThat(car.isAtPosition(1)).isTrue();
            assertThat(car.isAtPosition(0)).isFalse();
        }
    }
}