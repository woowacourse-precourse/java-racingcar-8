package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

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
            throw new IllegalArgumentException("자동차 이름이 5자를 넘겼습니다.");
        }
    }
}

public class CarTest {

    @Test
    void 차의_이름이_5자이하인_경우_성공_테스트() {
        Car car = new Car("abe12");

        assertThat(car).isNotNull();
    }
}
