package racingcar.domain.impl;

import racingcar.domain.CarFactory;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StandardCarFactoryTest {

    private CarFactory carFactory;

    @BeforeEach
    void setUp() {
        carFactory = new StandardCarFactory(5);
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외를 발생시킨다.")
    void createCars_With_Name_Exceeding_5_Chars_Should_Throw_Exception() {
        // given
        String longNameInput = "pobi,longname,woni";

        // when & then
        assertThatThrownBy(() -> carFactory.createCarsFromNames(longNameInput))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
