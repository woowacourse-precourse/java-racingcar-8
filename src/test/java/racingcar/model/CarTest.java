package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.util.ExceptionMessages;

public class CarTest {

    @DisplayName("[예외] 빈 문자열 이름 예외 처리")
    @Test
    void handleEmptyName() {
        assertThatThrownBy(() -> new Car(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.CAR_NAME_EMPTY.get());

    }

    @DisplayName("[예외] null 이름 예외 처리")
    @Test
    void handleNullName() {
        assertThatThrownBy(() -> new Car(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.CAR_NAME_NULL.get());

    }

    @DisplayName("[예외] 제어 문자 포함 이름 예외 처리")
    @Test
    void handleControlCharacterName() {
        assertThatThrownBy(() -> new Car("wo\ni"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.CAR_NAME_CONTAINS_CONTROL_CHARACTER.get());

    }

    @DisplayName("[예외] 최대 길이 이상의 이름 예외 처리")
    @Test
    void handleLongName() {
        assertThatThrownBy(() -> new Car("longname"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.CAR_NAME_LONGER_THAN_MAXIMUM.get());

    }

    @DisplayName("전진 횟수 정상 동작 확인")
    @Test
    void checkMoveNumber() {
        Car testCar = new Car("pobi");
        testCar.moveForward(4);
        assertThat(testCar.getMoveNumber()).isEqualTo(1);
        testCar.moveForward(1);
        assertThat(testCar.getMoveNumber()).isEqualTo(1);
    }

}
