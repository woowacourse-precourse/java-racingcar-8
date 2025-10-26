package racingcar.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.util.ExceptionMessages;

public class CarTest {

    @DisplayName("[예외] 빈 문자열 이름 예외 처리")
    @Test
    void handleEmptyName(){
        assertThatThrownBy(() -> new Car(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.CAR_NAME_EMPTY.get());

    }

    @DisplayName("[예외] null 이름 예외 처리")
    @Test
    void handleNullName(){
        assertThatThrownBy(() -> new Car(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.CAR_NAME_NULL.get());

    }

    @DisplayName("[예외] 최대 길이 이상의 이름 예외 처리")
    @Test
    void handleLongName(){
        assertThatThrownBy(() -> new Car("longname"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.CAR_NAME_LONGER_THAN_MAXIMUM.get());

    }

}
