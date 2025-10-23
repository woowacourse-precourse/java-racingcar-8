package racingcar.model;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.exception.ErrorMessage;

class CarTest {

    @Test
    @DisplayName("이름이 5글자 초과 경우 예외를 발생시킨다.")
    void throwExceptionWhenNameLengthExceedsFive() throws Exception{
        assertThatThrownBy(() -> new Car("pobiii"))
                  .isInstanceOf(IllegalArgumentException.class)
                  .hasMessage(ErrorMessage.INVALID_CAR_NAME_LENGTH.getMessage());

    }

    @Test
    @DisplayName("이름이 1글자 이상인 경우 정상적으로 생성된다.")
    void throwExceptionWhenNameLengthIsOne() throws Exception{
        // given
        Car car = new Car("pobi");

        // when, then
        assertThat(car.getName()).isEqualTo("pobi");
    }
    
    @Test
    @DisplayName("이름의 특수문자가 들어오는 경우 예외를 발생시킨다.")
    void throwExceptionWhenNameContainsSpecialCharacters() throws Exception{
        assertThatThrownBy(() -> new Car("pobi!"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.INVALID_CAR_NAME_FORMAT.getMessage());
    }

    @Test
    @DisplayName("이름에 숫자가 들어오는 경우 예외를 발생시킨다.")
    void throwExceptionWhenNameContainsNumber() throws Exception{
        assertThatThrownBy(() -> new Car("pobi1"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.INVALID_CAR_NAME_FORMAT.getMessage());
    }
}