package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("정상적인 자동차 생성")
    void createCar() {
        Car car = new Car("pobi");
        
        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition().getValue()).isEqualTo(0);
        assertThat(car.getDisplayString()).isEqualTo("pobi : ");
    }

    @Test
    @DisplayName("자동차 이동 - 4 이상일 때")
    void moveCarWhenValueIsFourOrMore() {
        Car car = new Car("pobi");
        
        car.move(4);
        assertThat(car.getPosition().getValue()).isEqualTo(1);
        assertThat(car.getDisplayString()).isEqualTo("pobi : -");
        
        car.move(5);
        assertThat(car.getPosition().getValue()).isEqualTo(2);
        assertThat(car.getDisplayString()).isEqualTo("pobi : --");
    }

    @Test
    @DisplayName("자동차 정지 - 3 이하일 때")
    void stopCarWhenValueIsThreeOrLess() {
        Car car = new Car("pobi");
        
        car.move(3);
        assertThat(car.getPosition().getValue()).isEqualTo(0);
        assertThat(car.getDisplayString()).isEqualTo("pobi : ");
        
        car.move(0);
        assertThat(car.getPosition().getValue()).isEqualTo(0);
    }

    @Test
    @DisplayName("빈 이름으로 자동차 생성 시 예외")
    void createCarWithEmptyName() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    @DisplayName("null 이름으로 자동차 생성 시 예외")
    void createCarWithNullName() {
        assertThatThrownBy(() -> new Car(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    @DisplayName("공백 이름으로 자동차 생성 시 예외")
    void createCarWithBlankName() {
        assertThatThrownBy(() -> new Car("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    @DisplayName("6글자 이름으로 자동차 생성 시 예외")
    void createCarWithLongName() {
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }

    @Test
    @DisplayName("자동차 동등성 비교")
    void carEquality() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("pobi");
        Car car3 = new Car("woni");

        assertThat(car1).isEqualTo(car2);
        assertThat(car1).isNotEqualTo(car3);
        assertThat(car1.hashCode()).isEqualTo(car2.hashCode());
    }
}
