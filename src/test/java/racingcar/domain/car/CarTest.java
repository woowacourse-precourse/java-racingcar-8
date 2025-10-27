package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.name.Name;
import racingcar.domain.move.MovePolicy;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {
    
    @Test
    @DisplayName("Car 생성 성공 case")
    void createCarSuccess() {
        Name name = new Name("pobi");
        Position position = new Position(3);

        Car car = new Car(name, position);
        
        assertThat(car.getName().getValue()).isEqualTo("pobi");
        assertThat(car.getPosition().getValue()).isEqualTo(3);
    }
    
    @Test
    @DisplayName("Car 초기 위치 생성 성공 case")
    void createCarWithInitialPositionSuccess() {
        Name name = new Name("pobi");
        
        Car car = Car.createWithInitialPosition(name);
        
        assertThat(car.getName().getValue()).isEqualTo("pobi");
        assertThat(car.getPosition().getValue()).isEqualTo(0);
    }
    
    @Test
    @DisplayName("Car이 이동 case")
    void moveWhenPolicySaysTrue() {
        Car car = Car.createWithInitialPosition(new Name("pobi"));
        MovePolicy alwaysMove = new AlwaysMovePolicy();
        
        car.move(alwaysMove);
        
        assertThat(car.getPosition().getValue()).isEqualTo(1);
    }
    
    @Test
    @DisplayName("Car이 이동하지 않는 case")
    void doNotMoveWhenPolicySaysFalse() {
        Car car = Car.createWithInitialPosition(new Name("pobi"));
        MovePolicy neverMove = new NeverMovePolicy();
        
        car.move(neverMove);
        
        assertThat(car.getPosition().getValue()).isEqualTo(0);
    }
    
    static class AlwaysMovePolicy implements MovePolicy {
        @Override
        public boolean shouldMove() {
            return true;
        }
    }
    
    static class NeverMovePolicy implements MovePolicy {
        @Override
        public boolean shouldMove() {
            return false;
        }
    }
}