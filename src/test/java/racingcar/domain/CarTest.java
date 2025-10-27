package racingcar.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class CarTest extends NsTest {
    
    @Test
    @DisplayName("자동차는 초기 위치가 0이다")
    void carHasInitialPositionZero() {
        // given
        CarName name = new CarName("pobi");
        
        // when
        Car car = new Car(name);
        
        // then
        assertThat(car.getPosition()).isEqualTo(0);
        assertThat(car.getPositionString()).isEqualTo("");
    }
    
    @Test
    @DisplayName("자동차는 무작위 값이 4 이상일 때 전진한다")
    void carMovesWhenRandomValueIsFourOrMore() {
        assertRandomNumberInRangeTest(
            () -> {
                // given
                CarName name = new CarName("pobi");
                Car car = new Car(name);
                
                // when
                car.move();
                
                // then
                assertThat(car.getPosition()).isEqualTo(1);
                assertThat(car.getPositionString()).isEqualTo("-");
            },
            4, 3
        );
    }
    
    @Test
    @DisplayName("자동차는 무작위 값이 3 이하일 때 멈춘다")
    void carStopsWhenRandomValueIsThreeOrLess() {
        assertRandomNumberInRangeTest(
            () -> {
                // given
                CarName name = new CarName("pobi");
                Car car = new Car(name);
                
                // when
                car.move();
                
                // then
                assertThat(car.getPosition()).isEqualTo(0);
                assertThat(car.getPositionString()).isEqualTo("");
            },
            3, 4
        );
    }
    
    @Test
    @DisplayName("자동차는 여러 번 전진할 수 있다")
    void carCanMoveMultipleTimes() {
        assertRandomNumberInRangeTest(
            () -> {
                // given
                CarName name = new CarName("pobi");
                Car car = new Car(name);
                
                // when
                car.move();
                car.move();
                car.move();
                
                // then
                assertThat(car.getPosition()).isEqualTo(3);
                assertThat(car.getPositionString()).isEqualTo("---");
            },
            4, 4, 4
        );
    }
    
    @Test
    @DisplayName("자동차 이름을 반환한다")
    void carReturnsName() {
        // given
        CarName name = new CarName("pobi");
        Car car = new Car(name);
        
        // when & then
        assertThat(car.getName()).isEqualTo(name);
    }
    
    @Test
    @DisplayName("자동차는 특정 위치에 있는지 확인할 수 있다")
    void carCanCheckPosition() {
        // given
        CarName name = new CarName("pobi");
        Car car = new Car(name, 3);
        
        // when & then
        assertThat(car.isAtPosition(3)).isTrue();
        assertThat(car.isAtPosition(2)).isFalse();
        assertThat(car.isAtPosition(4)).isFalse();
    }
    
    @Test
    @DisplayName("toString은 이름과 위치 문자열을 반환한다")
    void toStringReturnsNameAndPosition() {
        // given
        CarName name = new CarName("pobi");
        Car car = new Car(name, 3);
        
        // when & then
        assertThat(car.toString()).isEqualTo("pobi : ---");
    }
    
    @Override
    public void runMain() {
        // 테스트용 메인 메서드
    }
}
