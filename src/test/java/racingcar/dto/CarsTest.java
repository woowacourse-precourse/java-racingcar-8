package racingcar.dto;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.exception.ErrorMessage;
import racingcar.model.Car;

class CarsTest {
    
    @Test
    @DisplayName("차량의 수가 1대이하 경우 에러가 발생한다.")
    void throwExceptionWhenCarLessThanOne() throws Exception{
        assertThatThrownBy(() -> new Cars(List.of()))
                  .isInstanceOf(IllegalArgumentException.class)
                  .hasMessage(ErrorMessage.INVALID_CAR_NUMBER.getMessage());
    }

    @Test
    @DisplayName("차량의 수가 50대 초과인 경우 에러가 발생한다.")
    void throwExceptionWhenCarOverThanOne() throws Exception{

        List<Car> cars = new ArrayList<>();

        for (int i = 0; i <= 50; i++) {
            cars.add(new Car("car" + i));
        }

        assertThatThrownBy(() -> new Cars(cars))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.INVALID_CAR_NUMBER.getMessage());
    }

    @Test
    @DisplayName("차량 이름이 중목일 경우 예외가 발생한다.")
    void throwExceptionWhenCarNameIsDuplicated() throws Exception{
        Car car1 = new Car("pobi");
        Car car2 = new Car("pobi");

        assertThatThrownBy(() -> new Cars(List.of(car1, car2)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.DUPLICATE_CAR_NAME.getMessage());
    }

}