package racingcar.model;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RacingCarTest {

    @Test
    @DisplayName("자동차_이름_5자이하_테스트")
    void racingCarConstructorTest() {
        RacingCar racingCar = RacingCar.from("pobi");
        assertEquals("pobi", racingCar.getCarName());
    }

    @Test
    void racingCarConstructorFailTest() {
        assertThatThrownBy(()-> RacingCar.from("length"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}