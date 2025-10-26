package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.name.Name;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {
    
    @Test
    @DisplayName("Name과 Position으로 Car를 생성한다")
    void createCar() {
        // given
        Name name = new Name("pobi");
        Position position = new Position(3);
        
        // when
        Car car = new Car(name, position);
        
        // then
        assertThat(car.getName().getValue()).isEqualTo("pobi");
        assertThat(car.getPosition().getValue()).isEqualTo(3);
    }
    
    @Test
    @DisplayName("초기 위치로 Car를 생성한다")
    void createCarWithInitialPosition() {
        // given
        Name name = new Name("pobi");
        
        // when
        Car car = Car.createWithInitialPosition(name);
        
        // then
        assertThat(car.getName().getValue()).isEqualTo("pobi");
        assertThat(car.getPosition().getValue()).isEqualTo(0);
    }
}

