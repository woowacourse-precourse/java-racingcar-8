package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Car 클래스의 테스트 클래스
 * 자동차의 기본 기능을 테스트한다.
 */
class CarTest {

    @Test
    @DisplayName("자동차가 정상적으로 생성되어야 한다")
    void createCar_정상_케이스() {
        // given
        String carName = "pobi";

        // when
        Car car = new Car(carName);

        // then
        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
        assertThat(car.getPositionString()).isEqualTo("");
    }

    @Test
    @DisplayName("자동차 이름을 올바르게 조회해야 한다")
    void getName_정상_케이스() {
        // given
        Car car = new Car("woni");

        // when
        String name = car.getName();

        // then
        assertThat(name).isEqualTo("woni");
    }

    @Test
    @DisplayName("자동차 초기 위치는 0이어야 한다")
    void getPosition_초기_위치() {
        // given
        Car car = new Car("jun");

        // when
        int position = car.getPosition();

        // then
        assertThat(position).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차 초기 위치 문자열은 빈 문자열이어야 한다")
    void getPositionString_초기_위치() {
        // given
        Car car = new Car("pobi");

        // when
        String positionString = car.getPositionString();

        // then
        assertThat(positionString).isEqualTo("");
    }

    @Test
    @DisplayName("자동차가 전진 시도할 수 있어야 한다")
    void tryMove_전진_시도() {
        // given
        Car car = new Car("pobi");

        // when
        car.tryMove();

        // then
        // tryMove() 호출 시 예외가 발생하지 않으면 성공
        // 실제 전진 여부는 랜덤에 따라 달라질 수 있음
    }

    @Test
    @DisplayName("자동차가 여러 번 전진 시도할 수 있어야 한다")
    void tryMove_여러_번_시도() {
        // given
        Car car = new Car("woni");

        // when
        car.tryMove();
        car.tryMove();
        car.tryMove();

        // then
        // 여러 번 tryMove() 호출 시 예외가 발생하지 않으면 성공
    }

    @Test
    @DisplayName("자동차 이름이 null이어도 정상적으로 생성되어야 한다")
    void createCar_null_이름() {
        // given
        String nullName = null;

        // when
        Car car = new Car(nullName);

        // then
        assertThat(car.getName()).isNull();
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차 이름이 빈 문자열이어도 정상적으로 생성되어야 한다")
    void createCar_빈_문자열_이름() {
        // given
        String emptyName = "";

        // when
        Car car = new Car(emptyName);

        // then
        assertThat(car.getName()).isEmpty();
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 10, 100})
    @DisplayName("다양한 횟수만큼 전진 시도할 수 있어야 한다")
    void tryMove_다양한_횟수_시도(int tryCount) {
        // given
        Car car = new Car("test");

        // when & then
        // 여러 번 tryMove() 호출 시 예외가 발생하지 않으면 성공
        for (int i = 0; i < tryCount; i++) {
            car.tryMove();
        }
        // 예외가 발생하지 않으면 성공
    }

    @Test
    @DisplayName("자동차가 생성 후 즉시 전진 시도할 수 있어야 한다")
    void createCar_후_즉시_전진_시도() {
        // given
        Car car = new Car("pobi");

        // when & then
        // 생성 직후 tryMove() 호출이 가능해야 함
        car.tryMove();
        // 예외가 발생하지 않으면 성공
    }

    @Test
    @DisplayName("자동차가 연속으로 전진 시도할 수 있어야 한다")
    void tryMove_연속_시도() {
        // given
        Car car = new Car("woni");

        // when & then
        // 연속으로 tryMove() 호출이 가능해야 함
        car.tryMove();
        car.tryMove();
        car.tryMove();
        car.tryMove();
        car.tryMove();
        // 예외가 발생하지 않으면 성공
    }
}
