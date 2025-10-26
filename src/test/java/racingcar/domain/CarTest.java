package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("초기 위치: 0에서 시작")
    void car_InitialPosition_ShouldBeZero() {
        // given
        String carName = "pobi";
        
        // when
        Car car = new Car(carName);
        
        // then
        assertThat(car.getPosition()).isEqualTo(0);
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("전진 시 위치가 1 증가")
    void car_Move_ShouldIncreasePositionByOne() {
        // given
        Car car = new Car("pobi");
        int initialPosition = car.getPosition();
        
        // when
        car.move();
        
        // then
        assertThat(car.getPosition()).isEqualTo(initialPosition + 1);
    }

    @Test
    @DisplayName("정지 시 위치가 그대로 유지")
    void car_Stay_ShouldMaintainPosition() {
        // given
        Car car = new Car("pobi");
        car.move(); // 한 번 전진
        int positionAfterMove = car.getPosition();
        
        // when
        car.stay();
        
        // then
        assertThat(car.getPosition()).isEqualTo(positionAfterMove);
    }

    @Test
    @DisplayName("연속 전진: 여러 번 전진 시 위치 누적")
    void car_MultipleMoves_ShouldAccumulatePosition() {
        // given
        Car car = new Car("pobi");
        
        // when
        car.move();
        car.move();
        car.move();
        
        // then
        assertThat(car.getPosition()).isEqualTo(3);
    }

    @Test
    @DisplayName("위치 조회: 현재 위치 반환 확인")
    void car_GetPosition_ShouldReturnCurrentPosition() {
        // given
        Car car = new Car("pobi");
        car.move();
        car.move();
        
        // when
        int currentPosition = car.getPosition();
        
        // then
        assertThat(currentPosition).isEqualTo(2);
    }

}
