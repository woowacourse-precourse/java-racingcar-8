package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import racingcar.model.Car;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarTest {
    
    @Test
    @DisplayName("자동차 생성 시 이름 저장")
    void createCar() {
        // given & when
        Car car = new Car("pobi");
        
        // then
        assertThat(car.getName()).isEqualTo("pobi");
    }
    
    @Test
    @DisplayName("자동차 생성 시 초기 위치는 0")
    void initialPosition() {
        Car car = new Car("pobi");
        
        assertThat(car.getPosition()).isEqualTo(0);
    }
    
    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    @DisplayName("무작위 값이 4 이상일 때 전진")
    void moveForward(int randomValue) {
        Car car = new Car("pobi");
        
        car.move(randomValue);
        
        assertThat(car.getPosition()).isEqualTo(1);
    }
    
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("무작위 값이 3 이하이면 전진하지 않음")
    void notMove(int randomValue) {
        Car car = new Car("pobi");
        
        car.move(randomValue);
        
        assertThat(car.getPosition()).isEqualTo(0);
    }
    
    @Test
    @DisplayName("여러 번 전진 가능")
    void moveMultipleTimes() {
        Car car = new Car("pobi");
        
        car.move(5);
        car.move(6);
        car.move(7);
        
        assertThat(car.getPosition()).isEqualTo(3);
    }
    
    @Test
    @DisplayName("자동차 이름이 빈 문자열이면 예외 발생")
    void emptyName() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 문자열");
    }
    
    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    void nameTooLong() {
        assertThatThrownBy(() -> new Car("pobi123"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }
    
    @Test
    @DisplayName("위치 표시는 - 문자로 표현")
    void positionDisplay() {
        Car car = new Car("pobi");
        car.move(5);
        car.move(6);
        
        String display = car.getPositionDisplay();
        
        assertThat(display).isEqualTo("--");
    }
}