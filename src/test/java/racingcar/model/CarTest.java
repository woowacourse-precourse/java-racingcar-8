package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Car{
    private String carName;
    private int moving;

    public Car(String carName){
        validate(carName);
    }

    private void validate(String carName) {
        if(carName.length() > 5){
            throw new IllegalArgumentException("자동차 이름은 5자를 넘기만 안됩니다.");
        }
    }
}

public class CarTest {

    @Test
    void 차의_이름이_5자이하인_경우_성공_테스트() {
        Car car = new Car("abe12");

        assertThat(car).isNotNull();
    }

    @Test
    void 차의_이름이_5자_초과인_경우_에러_테스트(){
        String wrongName = "aek 156#";

        assertThatThrownBy(() -> new Car(wrongName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자를 넘기만 안됩니다.");

    }
}
