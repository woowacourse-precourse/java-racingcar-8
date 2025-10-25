package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.domain.Car.MAX_NAME_LENGTH;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.strategy.AlwaysMoveStrategy;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.NeverMoveStrategy;

class CarTest {

    private static final String CAR_NAME_1 = "a".repeat(MAX_NAME_LENGTH);
    private static final String CAR_NAME_2 = "b".repeat(MAX_NAME_LENGTH - 1);

    private final MoveStrategy alwaysMoveStrategy = new AlwaysMoveStrategy();
    private final MoveStrategy neverMoveStrategy = new NeverMoveStrategy();

    @ParameterizedTest
    @NullSource
    @EmptySource
    @ValueSource(strings = {" ", "   "})
    @DisplayName("자동차 이름이 null이거나 비어있으면 예외가 발생한다")
    void carNameNullOrBlank_throwsException(String invalidName) {
        assertThatThrownBy(() -> new Car(invalidName, alwaysMoveStrategy))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차 이름이 MAX_NAME_LENGTH를 초과하면 예외가 발생한다")
    void carNameExceedsMaxLength_throwsException() {
        String longName = "x".repeat(MAX_NAME_LENGTH + 1);

        assertThatThrownBy(() -> new Car(longName, alwaysMoveStrategy))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("정상적인 자동차 이름이면 생성된다")
    void validCarName_createsCar() {
        assertThatCode(() -> new Car(CAR_NAME_1, alwaysMoveStrategy))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("이동 조건이 true이면 distance가 증가한다")
    void moveConditionTrue_increasesDistance() {
        Car car = new Car(CAR_NAME_1, alwaysMoveStrategy);

        car.move();

        assertThat(car.getDistance()).isEqualTo(1);
    }

    @Test
    @DisplayName("이동 조건이 false이면 distance가 증가하지 않는다")
    void moveConditionFalse_distanceUnchanged() {
        Car car = new Car(CAR_NAME_1, neverMoveStrategy);

        car.move();

        assertThat(car.getDistance()).isZero();
    }

    @Test
    @DisplayName("fartherCar()는 더 멀리 간 자동차를 반환한다")
    void fartherCar_returnsCarWithGreaterDistance() {
        Car car1 = new Car(CAR_NAME_1, alwaysMoveStrategy);
        Car car2 = new Car(CAR_NAME_2, neverMoveStrategy);

        car1.move();

        Car farther = car1.fartherCar(car2);
        assertThat(farther.getName()).isEqualTo(CAR_NAME_1);
    }

    @Test
    @DisplayName("두 자동차가 같은 위치이면 isSamePositionAs()가 true를 반환한다")
    void samePositionAs_returnsTrueForSameDistance() {
        Car car1 = new Car(CAR_NAME_1, alwaysMoveStrategy);
        Car car2 = new Car(CAR_NAME_2, alwaysMoveStrategy);

        car1.move();
        car2.move();

        assertThat(car1.isSamePositionAs(car2)).isTrue();
    }

    @Test
    @DisplayName("toString()은 자동차 이름과 이동거리(-)를 출력한다")
    void toString_returnsNameAndDistance() {
        Car car = new Car(CAR_NAME_1, alwaysMoveStrategy);
        int moves = 2;

        for (int i = 0; i < moves; i++) {
            car.move();
        }

        assertThat(car.toString()).hasToString(formatCarString(CAR_NAME_1, moves));
    }

    // --- 헬퍼 메서드 ---
    private String formatCarString(String name, int distance) {
        return name + " : " + "-".repeat(distance);
    }
}
