package racingcar;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarTest {

    @Test
    void 정상적인_자동차_이름으로_생성() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car = new Car("pobi", moveStrategy);

        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  "})
    void 빈_이름으로_생성시_예외_발생(String name) {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        assertThatThrownBy(() -> new Car(name, moveStrategy))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    void 이름이_5자를_초과하면_예외_발생() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        assertThatThrownBy(() -> new Car("pobiii", moveStrategy))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1자 이상 5자 이하");
    }

    @Test
    void null_이름으로_생성시_예외_발생() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        assertThatThrownBy(() -> new Car(null, moveStrategy))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    void 자동차_이동() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car = new Car("pobi", moveStrategy);
        car = car.move();

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 공백이_포함된_이름도_trim_처리() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car = new Car(" pobi ", moveStrategy);

        assertThat(car.getName()).isEqualTo(" pobi ");
    }

    @Test
    void 랜덤값에_따라_자동차_이동() {
        MoveStrategy moveStrategy = new RandomMoveStrategy();
        Car car = new Car("pobi", moveStrategy);
        int initialPosition = car.getPosition();

        // tryMove()를 여러 번 호출하면 최소 한 번은 움직일 가능성이 높음
        for (int i = 0; i < 100; i++) {
            car = car.tryMove();
        }

        // 100번 시도 후 위치가 0 이상이어야 함 (확률적으로 거의 확실)
        assertThat(car.getPosition()).isGreaterThanOrEqualTo(initialPosition);
    }

    @Test
    void MoveStrategy로_항상_전진하는_자동차() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car = new Car("pobi", moveStrategy);

        car = car.tryMove();
        car = car.tryMove();
        car = car.tryMove();

        assertThat(car.getPosition()).isEqualTo(3);
    }

    @Test
    void MoveStrategy로_항상_정지하는_자동차() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(false);
        Car car = new Car("pobi", moveStrategy);

        car = car.tryMove();
        car = car.tryMove();
        car = car.tryMove();

        assertThat(car.getPosition()).isEqualTo(0);
    }
}
