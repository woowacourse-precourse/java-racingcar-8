package racingcar;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class CarTest {
    
    @Test
    void 정상적인_자동차_이름으로_생성() {
        Car car = new Car("pobi");
        
        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }
    
    @Test
    void 자동차_이름이_null이면_예외_발생() {
        assertThatThrownBy(() -> new Car(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }
    
    @Test
    void 자동차_이름이_빈_문자열이면_예외_발생() {
        assertThatThrownBy(() -> new Car(""))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }
    
    @Test
    void 자동차_이름이_5자_초과하면_예외_발생() {
        assertThatThrownBy(() -> new Car("abcdef"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("자동차 이름은 5자 이하만 가능합니다.");
    }
    
    @Test
    void 자동차_위치_출력_기능() {
        Car car = new Car("pobi");
        
        assertThat(car.getPositionDisplay()).isEqualTo("");
    }
}